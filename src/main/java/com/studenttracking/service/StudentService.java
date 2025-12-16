package com.studenttracking.service;

import com.studenttracking.dto.GradeDTO;
import com.studenttracking.dto.StudentPerformanceDTO;
import com.studenttracking.model.Achievement;
import com.studenttracking.model.Grade;
import com.studenttracking.model.Group;
import com.studenttracking.model.Student;
import com.studenttracking.repository.AchievementRepository;
import com.studenttracking.repository.GradeRepository;
import com.studenttracking.repository.GroupRepository;
import com.studenttracking.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;
    private final GradeRepository gradeRepository;
    private final AchievementRepository achievementRepository;

    // CRUD операции для студентов
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Студент не найден с id: " + id));
    }

    public Student createStudent(Student student) {
        if (student.getGroup() != null && student.getGroup().getId() != null) {
            Group group = groupRepository.findById(student.getGroup().getId())
                    .orElseThrow(() -> new RuntimeException("Группа не найдена"));
            student.setGroup(group);
        }
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Student student = getStudentById(id);
        student.setFullName(studentDetails.getFullName());
        student.setStudyForm(studentDetails.getStudyForm());
        student.setVkLink(studentDetails.getVkLink());
        student.setGitLink(studentDetails.getGitLink());
        
        if (studentDetails.getGroup() != null && studentDetails.getGroup().getId() != null) {
            Group group = groupRepository.findById(studentDetails.getGroup().getId())
                    .orElseThrow(() -> new RuntimeException("Группа не найдена"));
            student.setGroup(group);
        }
        
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public List<Student> getStudentsByGroup(Long groupId) {
        return studentRepository.findByGroupId(groupId);
    }

    // Расчет среднего балла
    public double calculateAverageScore(Long studentId) {
        List<Grade> grades = gradeRepository.findByStudentId(studentId);
        if (grades.isEmpty()) {
            return 0.0;
        }
        return grades.stream()
                .mapToInt(Grade::getScore)
                .average()
                .orElse(0.0);
    }

    // Получение количества достижений
    public int getAchievementsCount(Long studentId) {
        return achievementRepository.findByStudentId(studentId).size();
    }

    // Получение успеваемости студента
    public StudentPerformanceDTO getStudentPerformance(Long studentId) {
        Student student = getStudentById(studentId);
        double averageScore = calculateAverageScore(studentId);
        int achievementsCount = getAchievementsCount(studentId);
        
        List<GradeDTO> gradeDTOs = gradeRepository.findByStudentId(studentId).stream()
                .map(grade -> new GradeDTO(
                        grade.getId(),
                        grade.getPracticalWork().getTitle(),
                        grade.getScore(),
                        grade.getSubmissionDate()
                ))
                .collect(Collectors.toList());

        return new StudentPerformanceDTO(
                student.getId(),
                student.getFullName(),
                student.getGroup() != null ? student.getGroup().getDisplayName() : "",
                averageScore,
                achievementsCount,
                gradeDTOs
        );
    }

    // Сортировка студентов
    public List<StudentPerformanceDTO> getAllStudentsPerformance(String sortBy) {
        List<Student> students = studentRepository.findAll();
        
        List<StudentPerformanceDTO> performances = students.stream()
                .map(student -> getStudentPerformance(student.getId()))
                .collect(Collectors.toList());

        switch (sortBy != null ? sortBy.toLowerCase() : "") {
            case "name":
            case "fullname":
                performances.sort(Comparator.comparing(StudentPerformanceDTO::getFullName));
                break;
            case "average":
            case "averagescore":
                performances.sort(Comparator.comparing(StudentPerformanceDTO::getAverageScore).reversed());
                break;
            case "achievements":
            case "achievementscount":
                performances.sort(Comparator.comparing(StudentPerformanceDTO::getAchievementsCount).reversed());
                break;
            default:
                // Сортировка по результатам курса (средний балл)
                performances.sort(Comparator.comparing(StudentPerformanceDTO::getAverageScore).reversed());
        }

        return performances;
    }

    // Получение успеваемости по группе
    public List<StudentPerformanceDTO> getGroupPerformance(Long groupId, String sortBy) {
        List<Student> students = studentRepository.findByGroupId(groupId);
        
        List<StudentPerformanceDTO> performances = students.stream()
                .map(student -> getStudentPerformance(student.getId()))
                .collect(Collectors.toList());

        switch (sortBy != null ? sortBy.toLowerCase() : "") {
            case "name":
            case "fullname":
                performances.sort(Comparator.comparing(StudentPerformanceDTO::getFullName));
                break;
            case "average":
            case "averagescore":
                performances.sort(Comparator.comparing(StudentPerformanceDTO::getAverageScore).reversed());
                break;
            case "achievements":
            case "achievementscount":
                performances.sort(Comparator.comparing(StudentPerformanceDTO::getAchievementsCount).reversed());
                break;
            default:
                performances.sort(Comparator.comparing(StudentPerformanceDTO::getAverageScore).reversed());
        }

        return performances;
    }
}

