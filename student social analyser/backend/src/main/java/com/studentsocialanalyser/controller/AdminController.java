package com.studentsocialanalyser.controller;

import com.studentsocialanalyser.dto.CreateProblemRequest;
import com.studentsocialanalyser.dto.CreateStudentRequest;
import com.studentsocialanalyser.dto.StudentResponse;
import com.studentsocialanalyser.entity.Problem;
import com.studentsocialanalyser.service.ProblemService;
import com.studentsocialanalyser.service.StudentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final StudentService studentService;
    private final ProblemService problemService;

    public AdminController(StudentService studentService, ProblemService problemService) {
        this.studentService = studentService;
        this.problemService = problemService;
    }

    @PostMapping("/students")
    @PreAuthorize("hasRole('ADMIN')")
    public StudentResponse createStudent(@Valid @RequestBody CreateStudentRequest request) {
        return studentService.createStudent(request);
    }

    @PostMapping("/problems")
    @PreAuthorize("hasRole('ADMIN')")
    public Problem createProblem(@Valid @RequestBody CreateProblemRequest request) {
        return problemService.createProblem(request);
    }

    @GetMapping("/problems")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR','STUDENT')")
    public List<Problem> getProblems() {
        return problemService.getAllProblems();
    }
}
