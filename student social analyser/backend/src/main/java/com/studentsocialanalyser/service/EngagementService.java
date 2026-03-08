package com.studentsocialanalyser.service;

import com.studentsocialanalyser.dto.EngagementResponse;
import com.studentsocialanalyser.entity.EngagementScore;
import com.studentsocialanalyser.entity.Student;
import com.studentsocialanalyser.entity.Submission;
import com.studentsocialanalyser.enums.Difficulty;
import com.studentsocialanalyser.enums.RiskLevel;
import com.studentsocialanalyser.enums.SubmissionStatus;
import com.studentsocialanalyser.repository.ContestParticipationRepository;
import com.studentsocialanalyser.repository.EngagementScoreRepository;
import com.studentsocialanalyser.repository.StudentRepository;
import com.studentsocialanalyser.repository.SubmissionRepository;
import java.time.LocalDateTime;
import java.time.temporal.WeekFields;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class EngagementService {

    private static final int EASY_POINTS = 2;
    private static final int MEDIUM_POINTS = 4;
    private static final int HARD_POINTS = 6;
    private static final int CONTEST_POINTS = 5;
    private static final int WEEKLY_CONSISTENCY_POINTS = 3;

    private final StudentRepository studentRepository;
    private final SubmissionRepository submissionRepository;
    private final ContestParticipationRepository contestParticipationRepository;
    private final EngagementScoreRepository engagementScoreRepository;

    public EngagementService(StudentRepository studentRepository, SubmissionRepository submissionRepository,
                             ContestParticipationRepository contestParticipationRepository,
                             EngagementScoreRepository engagementScoreRepository) {
        this.studentRepository = studentRepository;
        this.submissionRepository = submissionRepository;
        this.contestParticipationRepository = contestParticipationRepository;
        this.engagementScoreRepository = engagementScoreRepository;
    }

    public EngagementResponse calculateAndFetchEngagement(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Student not found"));

        Set<Submission> acceptedUnique = submissionRepository.findByStudentIdAndStatus(studentId, SubmissionStatus.ACCEPTED)
                .stream()
                .collect(Collectors.toMap(s -> s.getProblem().getId(), s -> s, (left, right) -> left))
                .values()
                .stream()
                .collect(Collectors.toSet());

        Map<Difficulty, Long> solvedByDifficulty = acceptedUnique.stream()
                .collect(Collectors.groupingBy(s -> s.getProblem().getDifficulty(), Collectors.counting()));

        int easySolved = solvedByDifficulty.getOrDefault(Difficulty.EASY, 0L).intValue();
        int mediumSolved = solvedByDifficulty.getOrDefault(Difficulty.MEDIUM, 0L).intValue();
        int hardSolved = solvedByDifficulty.getOrDefault(Difficulty.HARD, 0L).intValue();

        int contestParticipations = contestParticipationRepository.findByStudentId(studentId).size();

        WeekFields weekFields = WeekFields.ISO;
        long consistentWeeks = acceptedUnique.stream()
                .map(Submission::getSubmittedAt)
                .map(dt -> dt.getYear() + "-" + dt.get(weekFields.weekOfWeekBasedYear()))
                .distinct()
                .count();

        int totalScore = (easySolved * EASY_POINTS)
                + (mediumSolved * MEDIUM_POINTS)
                + (hardSolved * HARD_POINTS)
                + (contestParticipations * CONTEST_POINTS)
                + ((int) consistentWeeks * WEEKLY_CONSISTENCY_POINTS);

        RiskLevel riskLevel = deriveRisk(totalScore);

        EngagementScore engagementScore = engagementScoreRepository.findByStudentId(studentId)
                .orElseGet(EngagementScore::new);
        engagementScore.setStudent(student);
        engagementScore.setTotalScore(totalScore);
        engagementScore.setRiskLevel(riskLevel);
        engagementScore.setLastCalculatedAt(LocalDateTime.now());
        engagementScoreRepository.save(engagementScore);

        return new EngagementResponse(
                studentId,
                totalScore,
                riskLevel,
                easySolved,
                mediumSolved,
                hardSolved,
                contestParticipations,
                (int) consistentWeeks,
                engagementScore.getLastCalculatedAt()
        );
    }

    public RiskLevel deriveRisk(int score) {
        if (score < 50) {
            return RiskLevel.HIGH_RISK;
        }
        if (score <= 80) {
            return RiskLevel.MEDIUM_RISK;
        }
        return RiskLevel.LOW_RISK;
    }
}
