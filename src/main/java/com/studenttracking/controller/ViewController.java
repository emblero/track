package com.studenttracking.controller;

import com.studenttracking.dto.StudentPerformanceDTO;
import com.studenttracking.model.*;
import com.studenttracking.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ViewController {

    private final StudentService studentService;
    private final GroupService groupService;
    private final PracticalWorkService practicalWorkService;
    private final GradeService gradeService;
    private final AchievementService achievementService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/students")
    public String students(@RequestParam(required = false) Long groupId, 
                          @RequestParam(required = false) String sortBy, Model model) {
        List<StudentPerformanceDTO> performances;
        if (groupId != null) {
            performances = studentService.getGroupPerformance(groupId, sortBy);
            model.addAttribute("groupId", groupId);
        } else {
            performances = studentService.getAllStudentsPerformance(sortBy);
        }
        model.addAttribute("performances", performances);
        model.addAttribute("groups", groupService.getAllGroups());
        return "students";
    }

    @GetMapping("/groups")
    public String groups(Model model) {
        model.addAttribute("groups", groupService.getAllGroups());
        return "groups";
    }

    @GetMapping("/practical-works")
    public String practicalWorks(Model model) {
        model.addAttribute("works", practicalWorkService.getAllPracticalWorks());
        return "practical-works";
    }

    @GetMapping("/grades")
    public String grades(@RequestParam(required = false) Long studentId, Model model) {
        List<Grade> grades;
        if (studentId != null) {
            grades = gradeService.getGradesByStudent(studentId);
            model.addAttribute("studentId", studentId);
        } else {
            grades = gradeService.getAllGrades();
        }
        model.addAttribute("grades", grades);
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("works", practicalWorkService.getAllPracticalWorks());
        return "grades";
    }
}


