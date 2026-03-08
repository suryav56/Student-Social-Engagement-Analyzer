package com.studentsocialanalyser.service;

import com.studentsocialanalyser.dto.CreateProblemRequest;
import com.studentsocialanalyser.entity.Problem;
import com.studentsocialanalyser.repository.ProblemRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProblemService {

    private final ProblemRepository problemRepository;

    public ProblemService(ProblemRepository problemRepository) {
        this.problemRepository = problemRepository;
    }

    public Problem createProblem(CreateProblemRequest request) {
        Problem problem = new Problem();
        problem.setTitle(request.getTitle());
        problem.setDifficulty(request.getDifficulty());
        return problemRepository.save(problem);
    }

    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }
}
