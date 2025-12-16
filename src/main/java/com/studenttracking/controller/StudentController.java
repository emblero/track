package com.studenttracking.controller;

import com.studenttracking.dto.StudentPerformanceDTO;
import com.studenttracking.model.Student;
import com.studenttracking.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(student));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @Valid @RequestBody Student studentDetails) {
        return ResponseEntity.ok(studentService.updateStudent(id, studentDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<Student>> getStudentsByGroup(@PathVariable Long groupId) {
        return ResponseEntity.ok(studentService.getStudentsByGroup(groupId));
    }

    @GetMapping("/{id}/performance")
    public ResponseEntity<StudentPerformanceDTO> getStudentPerformance(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentPerformance(id));
    }

    @GetMapping("/performance")
    public ResponseEntity<List<StudentPerformanceDTO>> getAllStudentsPerformance(
            @RequestParam(required = false) String sortBy) {
        return ResponseEntity.ok(studentService.getAllStudentsPerformance(sortBy));
    }

    @GetMapping("/group/{groupId}/performance")
    public ResponseEntity<List<StudentPerformanceDTO>> getGroupPerformance(
            @PathVariable Long groupId,
            @RequestParam(required = false) String sortBy) {
        return ResponseEntity.ok(studentService.getGroupPerformance(groupId, sortBy));
    }
}

