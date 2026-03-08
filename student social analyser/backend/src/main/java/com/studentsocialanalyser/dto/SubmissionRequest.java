package com.studentsocialanalyser.dto;

import com.studentsocialanalyser.enums.SubmissionStatus;
import jakarta.validation.constraints.NotNull;

public class SubmissionRequest {

    @NotNull
    private Long studentId;

    @NotNull
    private Long problemId;

    @NotNull
    private SubmissionStatus status;

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getProblemId() {
        return problemId;
    }

    public void setProblemId(Long problemId) {
        this.problemId = problemId;
    }

    public SubmissionStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionStatus status) {
        this.status = status;
    }
}
