package com.studentsocialanalyser.service;

import com.studentsocialanalyser.dto.HighRiskStudent;
import com.studentsocialanalyser.dto.InstructorDashboardResponse;
import com.studentsocialanalyser.dto.TrendPoint;
import com.studentsocialanalyser.entity.EngagementScore;
import com.studentsocialanalyser.entity.Submission;
import com.studentsocialanalyser.enums.RiskLevel;
import com.studentsocialanalyser.enums.UserRole;
import com.studentsocialanalyser.repository.EngagementScoreRepository;
import com.studentsocialanalyser.repository.StudentRepository;
import com.studentsocialanalyser.repository.SubmissionRepository;
import java.time.LocalDateTime;
import java.time.temporal.WeekFields;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class InstructorDashboardService {

    private final StudentRepository studentRepository;
    private final EngagementScoreRepository engagementScoreRepository;
    private final SubmissionRepository submissionRepository;
    private final EngagementService engagementService;

    public InstructorDashboardService(StudentRepository studentRepository, EngagementScoreRepository engagementScoreRepository,
                                      SubmissionRepository submissionRepository, EngagementService engagementService) {
        this.studentRepository = studentRepository;
        this.engagementScoreRepository = engagementScoreRepository;
        this.submissionRepository = submissionRepository;
        this.engagementService = engagementService;
    }

    public InstructorDashboardResponse getDashboard() {
        studentRepository.findAll().stream()
                .filter(s -> s.getRole() == UserRole.STUDENT)
                .forEach(s -> engagementService.calculateAndFetchEngagement(s.getId()));

        List<EngagementScore> allScores = engagementScoreRepository.findAll();
        long totalStudents = studentRepository.findAll().stream().filter(s -> s.getRole() == UserRole.STUDENT).count();
        long highRisk = allScores.stream().filter(s -> s.getRiskLevel() == RiskLevel.HIGH_RISK).count();
        long mediumRisk = allScores.stream().filter(s -> s.getRiskLevel() == RiskLevel.MEDIUM_RISK).count();
        long lowRisk = allScores.stream().filter(s -> s.getRiskLevel() == RiskLevel.LOW_RISK).count();

        List<HighRiskStudent> highRiskList = allScores.stream()
                .filter(s -> s.getRiskLevel() == RiskLevel.HIGH_RISK)
                .sorted(Comparator.comparingInt(EngagementScore::getTotalScore))
                .map(s -> new HighRiskStudent(
                        s.getStudent().getId(),
                        s.getStudent().getName(),
                        s.getStudent().getEmail(),
                        s.getTotalScore()
                ))
                .toList();

        LocalDateTime eightWeeksAgo = LocalDateTime.now().minusWeeks(8);
        WeekFields weekFields = WeekFields.of(Locale.getDefault());
        Map<String, Long> trends = submissionRepository.findBySubmittedAtAfter(eightWeeksAgo).stream()
                .collect(Collectors.groupingBy(
                        s -> weekKey(s, weekFields),
                        Collectors.counting()
                ));

        List<TrendPoint> trendPoints = trends.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> new TrendPoint(e.getKey(), e.getValue()))
                .toList();

        return new InstructorDashboardResponse(totalStudents, highRisk, mediumRisk, lowRisk, highRiskList, trendPoints);
    }

    private String weekKey(Submission submission, WeekFields weekFields) {
        int year = submission.getSubmittedAt().getYear();
        int week = submission.getSubmittedAt().get(weekFields.weekOfWeekBasedYear());
        return year + "-W" + String.format("%02d", week);
    }
}
