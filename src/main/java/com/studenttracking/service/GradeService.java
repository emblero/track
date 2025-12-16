package com.studenttracking.service;

import com.studenttracking.model.Grade;
import com.studenttracking.model.PracticalWork;
import com.studenttracking.model.Student;
import com.studenttracking.repository.GradeRepository;
import com.studenttracking.repository.PracticalWorkRepository;
import com.studenttracking.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class GradeService {

    @Autowired
    private GradeRepository gradeRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PracticalWorkRepository practicalWorkRepository;

    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    public Grade getGradeById(Long id) {
        return gradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Оценка не найдена с id: " + id));
    }

    public Grade createGrade(Grade grade) {
        // Проверка и установка связей
        if (grade.getStudent() != null && grade.getStudent().getId() != null) {
            Student student = studentRepository.findById(grade.getStudent().getId())
                    .orElseThrow(() -> new RuntimeException("Студент не найден"));
            grade.setStudent(student);
        }

        if (grade.getPracticalWork() != null && grade.getPracticalWork().getId() != null) {
            PracticalWork practicalWork = practicalWorkRepository.findById(grade.getPracticalWork().getId())
                    .orElseThrow(() -> new RuntimeException("Практическая работа не найдена"));
            grade.setPracticalWork(practicalWork);
        }

        if (grade.getSubmissionDate() == null) {
            grade.setSubmissionDate(LocalDate.now());
        }

        // Проверка диапазона оценки
        if (grade.getScore() < 0 || grade.getScore() > 100) {
            throw new RuntimeException("Оценка должна быть в диапазоне от 0 до 100");
        }

        return gradeRepository.save(grade);
    }

    public Grade updateGrade(Long id, Grade gradeDetails) {
        Grade grade = getGradeById(id);
        grade.setScore(gradeDetails.getScore());
        grade.setSubmissionDate(gradeDetails.getSubmissionDate());

        if (gradeDetails.getStudent() != null && gradeDetails.getStudent().getId() != null) {
            Student student = studentRepository.findById(gradeDetails.getStudent().getId())
                    .orElseThrow(() -> new RuntimeException("Студент не найден"));
            grade.setStudent(student);
        }

        if (gradeDetails.getPracticalWork() != null && gradeDetails.getPracticalWork().getId() != null) {
            PracticalWork practicalWork = practicalWorkRepository.findById(gradeDetails.getPracticalWork().getId())
                    .orElseThrow(() -> new RuntimeException("Практическая работа не найдена"));
            grade.setPracticalWork(practicalWork);
        }

        if (grade.getScore() < 0 || grade.getScore() > 100) {
            throw new RuntimeException("Оценка должна быть в диапазоне от 0 до 100");
        }

        return gradeRepository.save(grade);
    }

    public void deleteGrade(Long id) {
        gradeRepository.deleteById(id);
    }

    public List<Grade> getGradesByStudent(Long studentId) {
        return gradeRepository.findByStudentId(studentId);
    }

    public List<Grade> getGradesByPracticalWork(Long practicalWorkId) {
        return gradeRepository.findByPracticalWorkId(practicalWorkId);
    }
}


