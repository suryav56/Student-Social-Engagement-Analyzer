package com.studentsocialanalyser.controller;

import com.studentsocialanalyser.dto.EngagementResponse;
import com.studentsocialanalyser.service.EngagementService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/engagement")
public class EngagementController {

    private final EngagementService engagementService;

    public EngagementController(EngagementService engagementService) {
        this.engagementService = engagementService;
    }

    @GetMapping("/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR','STUDENT')")
    public EngagementResponse getEngagement(@PathVariable Long studentId) {
        return engagementService.calculateAndFetchEngagement(studentId);
    }
}
