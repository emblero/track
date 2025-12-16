package com.studenttracking.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "groups")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "enrollment_year", nullable = false)
    private int enrollmentYear; // год зачисления

    @Column(name = "group_number", nullable = false)
    private int groupNumber; // номер группы

    @Column(name = "subgroup_number", nullable = false)
    private int subgroupNumber; // номер подгруппы

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Student> students;

    public String getDisplayName() {
        return enrollmentYear + "-" + groupNumber + "-" + subgroupNumber;
    }
}

