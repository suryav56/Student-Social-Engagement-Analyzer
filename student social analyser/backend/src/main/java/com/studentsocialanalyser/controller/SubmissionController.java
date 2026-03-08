package com.studentsocialanalyser.controller;

import com.studentsocialanalyser.dto.SubmissionRequest;
import com.studentsocialanalyser.dto.SubmissionResponse;
import com.studentsocialanalyser.service.SubmissionService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public SubmissionResponse submit(@Valid @RequestBody SubmissionRequest request) {
        return submissionService.recordSubmission(request);
    }
}
