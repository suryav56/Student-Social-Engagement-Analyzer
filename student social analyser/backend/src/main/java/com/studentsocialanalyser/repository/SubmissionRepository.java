package com.studentsocialanalyser.repository;

import com.studentsocialanalyser.entity.Submission;
import com.studentsocialanalyser.enums.SubmissionStatus;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findByStudentId(Long studentId);

    List<Submission> findByStudentIdAndStatus(Long studentId, SubmissionStatus status);

    List<Submission> findBySubmittedAtAfter(LocalDateTime submittedAt);
}
