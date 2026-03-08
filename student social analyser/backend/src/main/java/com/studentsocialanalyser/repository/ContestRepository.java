package com.studentsocialanalyser.repository;

import com.studentsocialanalyser.entity.Contest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContestRepository extends JpaRepository<Contest, Long> {
}
