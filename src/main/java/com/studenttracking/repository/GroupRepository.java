package com.studenttracking.repository;

import com.studenttracking.model.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
    Optional<Group> findByEnrollmentYearAndGroupNumberAndSubgroupNumber(
            int enrollmentYear, int groupNumber, int subgroupNumber);
}


