package com.studenttracking.repository;

import com.studenttracking.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    List<Grade> findByStudentId(Long studentId);
    
    List<Grade> findByPracticalWorkId(Long practicalWorkId);
    
    @Query("SELECT g FROM Grade g WHERE g.student.id = :studentId AND g.practicalWork.id = :practicalWorkId")
    List<Grade> findByStudentIdAndPracticalWorkId(Long studentId, Long practicalWorkId);
}


