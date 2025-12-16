package com.studenttracking.controller;

import com.studenttracking.model.Achievement;
import com.studenttracking.service.AchievementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/achievements")
@CrossOrigin(origins = "*")
public class AchievementController {

    @Autowired
    private AchievementService achievementService;

    @GetMapping
    public ResponseEntity<List<Achievement>> getAllAchievements() {
        return ResponseEntity.ok(achievementService.getAllAchievements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Achievement> getAchievementById(@PathVariable Long id) {
        try {
            Achievement achievement = achievementService.getAchievementById(id);
            return ResponseEntity.ok(achievement);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Achievement> createAchievement(@Valid @RequestBody Achievement achievement) {
        try {
            Achievement createdAchievement = achievementService.createAchievement(achievement);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdAchievement);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Achievement> updateAchievement(
            @PathVariable Long id, 
            @Valid @RequestBody Achievement achievementDetails) {
        try {
            Achievement updatedAchievement = achievementService.updateAchievement(id, achievementDetails);
            return ResponseEntity.ok(updatedAchievement);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAchievement(@PathVariable Long id) {
        try {
            achievementService.deleteAchievement(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Achievement>> getAchievementsByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(achievementService.getAchievementsByStudent(studentId));
    }
}


