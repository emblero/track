package com.studenttracking.controller;

import com.studenttracking.model.PracticalWork;
import com.studenttracking.service.PracticalWorkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/practical-works")
@CrossOrigin(origins = "*")
public class PracticalWorkController {

    @Autowired
    private PracticalWorkService practicalWorkService;

    @GetMapping
    public ResponseEntity<List<PracticalWork>> getAllPracticalWorks() {
        return ResponseEntity.ok(practicalWorkService.getAllPracticalWorks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PracticalWork> getPracticalWorkById(@PathVariable Long id) {
        try {
            PracticalWork practicalWork = practicalWorkService.getPracticalWorkById(id);
            return ResponseEntity.ok(practicalWork);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<PracticalWork> createPracticalWork(@Valid @RequestBody PracticalWork practicalWork) {
        PracticalWork createdWork = practicalWorkService.createPracticalWork(practicalWork);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdWork);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PracticalWork> updatePracticalWork(
            @PathVariable Long id, 
            @Valid @RequestBody PracticalWork practicalWorkDetails) {
        try {
            PracticalWork updatedWork = practicalWorkService.updatePracticalWork(id, practicalWorkDetails);
            return ResponseEntity.ok(updatedWork);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePracticalWork(@PathVariable Long id) {
        try {
            practicalWorkService.deletePracticalWork(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}


