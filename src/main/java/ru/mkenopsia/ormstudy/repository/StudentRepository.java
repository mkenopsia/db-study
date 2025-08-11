package ru.mkenopsia.ormstudy.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.mkenopsia.ormstudy.model.Student;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    @Query(value = "SELECT s FROM Student s " +
        "LEFT JOIN FETCH s.achievements " +
        "LEFT JOIN FETCH  s.projects " +
        "WHERE s.name = :name")
//    @EntityGraph("Student.withAchievementsAndProjects")
    Optional<Student> getStudentWithAchievementsAndProjectsByName(String name);

    Optional<Student> findByName(String name);
}
