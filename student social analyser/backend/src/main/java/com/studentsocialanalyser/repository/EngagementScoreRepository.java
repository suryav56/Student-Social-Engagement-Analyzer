package com.studentsocialanalyser.repository;

import com.studentsocialanalyser.entity.EngagementScore;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EngagementScoreRepository extends JpaRepository<EngagementScore, Long> {
    Optional<EngagementScore> findByStudentId(Long studentId);
}
