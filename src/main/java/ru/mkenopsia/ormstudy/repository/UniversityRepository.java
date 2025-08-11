package ru.mkenopsia.ormstudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.mkenopsia.ormstudy.model.University;

import java.util.Optional;

@Repository
public interface UniversityRepository extends JpaRepository<University, Integer> {

    @Query(value = "select u from University u " +
            "left join fetch u.students " +
            "where u.name = :name")
    Optional<University> getUniversityWithStudentsByName(String name);

    Optional<University> findByName(String name);
}
