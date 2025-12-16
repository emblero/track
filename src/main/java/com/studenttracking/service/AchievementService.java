package com.studenttracking.service;

import com.studenttracking.model.Achievement;
import com.studenttracking.model.Student;
import com.studenttracking.repository.AchievementRepository;
import com.studenttracking.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AchievementService {

    @Autowired
    private AchievementRepository achievementRepository;

    @Autowired
    private StudentRepository studentRepository;

    public List<Achievement> getAllAchievements() {
        return achievementRepository.findAll();
    }

    public Achievement getAchievementById(Long id) {
        return achievementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Достижение не найдено с id: " + id));
    }

    public Achievement createAchievement(Achievement achievement) {
        if (achievement.getStudent() != null && achievement.getStudent().getId() != null) {
            Student student = studentRepository.findById(achievement.getStudent().getId())
                    .orElseThrow(() -> new RuntimeException("Студент не найден"));
            achievement.setStudent(student);
        }
        return achievementRepository.save(achievement);
    }

    public Achievement updateAchievement(Long id, Achievement achievementDetails) {
        Achievement achievement = getAchievementById(id);
        achievement.setTitle(achievementDetails.getTitle());
        achievement.setDescription(achievementDetails.getDescription());

        if (achievementDetails.getStudent() != null && achievementDetails.getStudent().getId() != null) {
            Student student = studentRepository.findById(achievementDetails.getStudent().getId())
                    .orElseThrow(() -> new RuntimeException("Студент не найден"));
            achievement.setStudent(student);
        }

        return achievementRepository.save(achievement);
    }

    public void deleteAchievement(Long id) {
        achievementRepository.deleteById(id);
    }

    public List<Achievement> getAchievementsByStudent(Long studentId) {
        return achievementRepository.findByStudentId(studentId);
    }
}


