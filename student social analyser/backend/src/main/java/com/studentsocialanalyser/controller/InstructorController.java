package com.studentsocialanalyser.controller;

import com.studentsocialanalyser.dto.InstructorDashboardResponse;
import com.studentsocialanalyser.service.InstructorDashboardService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/instructor")
public class InstructorController {

    private final InstructorDashboardService instructorDashboardService;

    public InstructorController(InstructorDashboardService instructorDashboardService) {
        this.instructorDashboardService = instructorDashboardService;
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasAnyRole('INSTRUCTOR','ADMIN')")
    public InstructorDashboardResponse dashboard() {
        return instructorDashboardService.getDashboard();
    }
}
