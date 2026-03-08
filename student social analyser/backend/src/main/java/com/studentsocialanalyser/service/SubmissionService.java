package com.studentsocialanalyser.service;

import com.studentsocialanalyser.dto.SubmissionRequest;
import com.studentsocialanalyser.dto.SubmissionResponse;
import com.studentsocialanalyser.entity.Problem;
import com.studentsocialanalyser.entity.Student;
import com.studentsocialanalyser.entity.Submission;
import com.studentsocialanalyser.repository.ProblemRepository;
import com.studentsocialanalyser.repository.StudentRepository;
import com.studentsocialanalyser.repository.SubmissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final StudentRepository studentRepository;
    private final ProblemRepository problemRepository;

    public SubmissionService(SubmissionRepository submissionRepository, StudentRepository studentRepository,
                             ProblemRepository problemRepository) {
        this.submissionRepository = submissionRepository;
        this.studentRepository = studentRepository;
        this.problemRepository = problemRepository;
    }

    public SubmissionResponse recordSubmission(SubmissionRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Student not found"));
        Problem problem = problemRepository.findById(request.getProblemId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Problem not found"));

        Submission submission = new Submission();
        submission.setStudent(student);
        submission.setProblem(problem);
        submission.setStatus(request.getStatus());
        Submission saved = submissionRepository.save(submission);

        return new SubmissionResponse(
                saved.getId(),
                saved.getStudent().getId(),
                saved.getProblem().getId(),
                saved.getStatus(),
                saved.getSubmittedAt()
        );
    }
}
