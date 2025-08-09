package ru.mkenopsia.ormstudy.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(schema = "student_management", name = "t_student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "c_name")
    private String name;

    @Column(name = "c_surname")
    private String surname;

    @Column(name = "c_age")
    private Integer age;

    @Column(name = "c_course")
    private Integer course;

    @ManyToOne
    @JoinColumn(
            name = "c_university_id",
            foreignKey = @ForeignKey(name = "fk_student_university")
    )
    private University university;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            schema = "student_management",
            name = "t_student_achievement",
            joinColumns = @JoinColumn(name = "c_student_id"),
            inverseJoinColumns = @JoinColumn(name = "c_achievement_id"),
            foreignKey = @ForeignKey(name = "fk_student_achievement_student"),
            inverseForeignKey = @ForeignKey(name = "fk_student_achievement_achievement")
    )
    private List<Achievement> achievements = new ArrayList<>();

    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY)
    private List<Project> projects;
}
