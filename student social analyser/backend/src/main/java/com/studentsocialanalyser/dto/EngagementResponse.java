package com.studentsocialanalyser.dto;

import com.studentsocialanalyser.enums.RiskLevel;
import java.time.LocalDateTime;

public class EngagementResponse {
    private Long studentId;
    private int totalScore;
    private RiskLevel riskLevel;
    private int easySolved;
    private int mediumSolved;
    private int hardSolved;
    private int contestParticipations;
    private int consistentWeeks;
    private LocalDateTime lastCalculatedAt;

    public EngagementResponse(Long studentId, int totalScore, RiskLevel riskLevel, int easySolved, int mediumSolved,
                              int hardSolved, int contestParticipations, int consistentWeeks, LocalDateTime lastCalculatedAt) {
        this.studentId = studentId;
        this.totalScore = totalScore;
        this.riskLevel = riskLevel;
        this.easySolved = easySolved;
        this.mediumSolved = mediumSolved;
        this.hardSolved = hardSolved;
        this.contestParticipations = contestParticipations;
        this.consistentWeeks = consistentWeeks;
        this.lastCalculatedAt = lastCalculatedAt;
    }

    public Long getStudentId() {
        return studentId;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public int getEasySolved() {
        return easySolved;
    }

    public int getMediumSolved() {
        return mediumSolved;
    }

    public int getHardSolved() {
        return hardSolved;
    }

    public int getContestParticipations() {
        return contestParticipations;
    }

    public int getConsistentWeeks() {
        return consistentWeeks;
    }

    public LocalDateTime getLastCalculatedAt() {
        return lastCalculatedAt;
    }
}
