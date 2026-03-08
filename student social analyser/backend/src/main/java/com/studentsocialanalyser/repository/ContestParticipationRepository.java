package com.studentsocialanalyser.repository;

import com.studentsocialanalyser.entity.ContestParticipation;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContestParticipationRepository extends JpaRepository<ContestParticipation, Long> {
    List<ContestParticipation> findByStudentId(Long studentId);
}
