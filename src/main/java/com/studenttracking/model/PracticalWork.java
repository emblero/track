package com.studenttracking.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "practical_works")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PracticalWork {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название не может быть пустым")
    @Column(nullable = false)
    private String title; // название

    @Column(columnDefinition = "TEXT")
    private String description; // описание

    @OneToMany(mappedBy = "practicalWork", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Grade> grades;
}

