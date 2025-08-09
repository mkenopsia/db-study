package ru.mkenopsia.ormstudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mkenopsia.ormstudy.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
