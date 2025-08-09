package ru.mkenopsia.ormstudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.mkenopsia.ormstudy.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
