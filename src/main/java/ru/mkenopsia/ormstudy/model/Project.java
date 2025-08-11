package ru.mkenopsia.ormstudy.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(schema = "student_management", name = "t_project")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "c_name")
    private String name;

    @ManyToOne
    @JoinColumn(
            name = "c_student_id",
            foreignKey = @ForeignKey(name = "fk_project_student")
    )
    @JsonBackReference
    private Student student;
}
