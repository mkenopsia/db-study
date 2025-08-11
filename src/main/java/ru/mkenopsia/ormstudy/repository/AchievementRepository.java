package ru.mkenopsia.ormstudy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.mkenopsia.ormstudy.model.Achievement;

import java.util.Optional;

@Repository
public interface AchievementRepository extends JpaRepository<Achievement, Integer> {
    @Query(value = "select a from Achievement a " +
            "left join fetch a.students " +
            "where a.name = :name")
    Optional<Achievement> getAchievementWithStudentsByName(String name);

    Optional<Achievement> findByName(String name);
}
