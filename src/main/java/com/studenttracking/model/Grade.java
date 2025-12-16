package com.studenttracking.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "grades")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "practical_work_id", nullable = false)
    @NotNull(message = "Практическая работа обязательна")
    private PracticalWork practicalWork;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    @NotNull(message = "Студент обязателен")
    private Student student;

    @Min(value = 0, message = "Оценка не может быть меньше 0")
    @Max(value = 100, message = "Оценка не может быть больше 100")
    @Column(nullable = false)
    private int score; // оценка за защиту (0-100 баллов)

    @Column(name = "submission_date", nullable = false)
    @NotNull(message = "Дата сдачи обязательна")
    private LocalDate submissionDate;
}

