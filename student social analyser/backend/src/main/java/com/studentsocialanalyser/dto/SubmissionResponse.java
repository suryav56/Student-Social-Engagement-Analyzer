package com.studentsocialanalyser.dto;

import com.studentsocialanalyser.enums.SubmissionStatus;
import java.time.LocalDateTime;

public class SubmissionResponse {
    private Long id;
    private Long studentId;
    private Long problemId;
    private SubmissionStatus status;
    private LocalDateTime submittedAt;

    public SubmissionResponse(Long id, Long studentId, Long problemId, SubmissionStatus status, LocalDateTime submittedAt) {
        this.id = id;
        this.studentId = studentId;
        this.problemId = problemId;
        this.status = status;
        this.submittedAt = submittedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public Long getProblemId() {
        return problemId;
    }

    public SubmissionStatus getStatus() {
        return status;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }
}
