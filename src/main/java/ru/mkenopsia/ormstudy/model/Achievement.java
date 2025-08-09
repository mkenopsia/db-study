package ru.mkenopsia.ormstudy.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(schema = "student_management", name = "t_achievement")
public class Achievement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "c_name")
    private String name;

    @ManyToMany(mappedBy = "achievements")
    private List<Student> students = new ArrayList<>();
}
