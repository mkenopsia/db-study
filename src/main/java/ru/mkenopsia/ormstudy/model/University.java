package ru.mkenopsia.ormstudy.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(schema = "student_management", name = "t_university")
public class University {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "c_name")
    private String name;

    @Column(name = "c_city")
    private String city;

    @OneToMany(mappedBy = "university", fetch = FetchType.LAZY)
    @JsonBackReference
    private List<Student> students = new ArrayList<>();
}
