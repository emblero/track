package com.studenttracking.repository;

import com.studenttracking.model.PracticalWork;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PracticalWorkRepository extends JpaRepository<PracticalWork, Long> {
}


