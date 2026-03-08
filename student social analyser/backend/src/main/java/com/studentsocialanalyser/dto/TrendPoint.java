package com.studentsocialanalyser.dto;

public class TrendPoint {
    private String week;
    private long submissions;

    public TrendPoint(String week, long submissions) {
        this.week = week;
        this.submissions = submissions;
    }

    public String getWeek() {
        return week;
    }

    public long getSubmissions() {
        return submissions;
    }
}
