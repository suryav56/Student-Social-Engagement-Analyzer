package com.studentsocialanalyser.dto;

import java.util.List;

public class InstructorDashboardResponse {
    private long totalStudents;
    private long highRiskStudents;
    private long mediumRiskStudents;
    private long lowRiskStudents;
    private List<HighRiskStudent> highRiskList;
    private List<TrendPoint> weeklySubmissionTrends;

    public InstructorDashboardResponse(long totalStudents, long highRiskStudents, long mediumRiskStudents,
                                       long lowRiskStudents, List<HighRiskStudent> highRiskList,
                                       List<TrendPoint> weeklySubmissionTrends) {
        this.totalStudents = totalStudents;
        this.highRiskStudents = highRiskStudents;
        this.mediumRiskStudents = mediumRiskStudents;
        this.lowRiskStudents = lowRiskStudents;
        this.highRiskList = highRiskList;
        this.weeklySubmissionTrends = weeklySubmissionTrends;
    }

    public long getTotalStudents() {
        return totalStudents;
    }

    public long getHighRiskStudents() {
        return highRiskStudents;
    }

    public long getMediumRiskStudents() {
        return mediumRiskStudents;
    }

    public long getLowRiskStudents() {
        return lowRiskStudents;
    }

    public List<HighRiskStudent> getHighRiskList() {
        return highRiskList;
    }

    public List<TrendPoint> getWeeklySubmissionTrends() {
        return weeklySubmissionTrends;
    }
}
