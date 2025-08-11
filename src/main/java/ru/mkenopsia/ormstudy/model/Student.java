package ru.mkenopsia.ormstudy.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//@NamedEntityGraph(
//        name = "Student.withAchievementsAndProjects",
//        attributeNodes = {
//                @NamedAttributeNode("achievements"),
//                @NamedAttributeNode("projects")
//        }
//)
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
    @JsonManagedReference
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
    @JsonManagedReference
    private Set<Achievement> achievements = new HashSet<>();

    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY)
    @JsonManagedReference
    private Set<Project> projects;
}
