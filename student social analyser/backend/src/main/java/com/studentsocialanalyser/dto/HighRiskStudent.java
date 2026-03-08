package com.studentsocialanalyser.dto;

public class HighRiskStudent {
    private Long id;
    private String name;
    private String email;
    private int score;

    public HighRiskStudent(Long id, String name, String email, int score) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.score = score;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getScore() {
        return score;
    }
}
