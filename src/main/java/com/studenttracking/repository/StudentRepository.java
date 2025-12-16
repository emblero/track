package com.studenttracking.repository;

import com.studenttracking.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByGroupId(Long groupId);
    
    List<Student> findByFullNameContainingIgnoreCase(String name);
    
    @Query("SELECT s FROM Student s ORDER BY s.fullName")
    List<Student> findAllOrderByFullName();
}


