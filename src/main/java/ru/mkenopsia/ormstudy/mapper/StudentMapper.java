package ru.mkenopsia.ormstudy.mapper;

import org.mapstruct.*;
import ru.mkenopsia.ormstudy.dto.StudentDto;
import ru.mkenopsia.ormstudy.model.Achievement;
import ru.mkenopsia.ormstudy.model.Project;
import ru.mkenopsia.ormstudy.model.Student;
import ru.mkenopsia.ormstudy.repository.AchievementRepository;
import ru.mkenopsia.ormstudy.repository.ProjectRepository;
import ru.mkenopsia.ormstudy.repository.UniversityRepository;

import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Mapper(
        componentModel = "spring",
        uses = {UniversityRepository.class, AchievementRepository.class, ProjectRepository.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        imports = {Achievement.class, Project.class}
)
public interface StudentMapper {

    @Mapping(target = "university", ignore = true)
    @Mapping(target = "achievements", ignore = true)
    @Mapping(target = "projects", ignore = true)
    Student toEntity(
            StudentDto dto,
            @Context UniversityRepository universityRepository,
            @Context AchievementRepository achievementRepository
    );

    @Mapping(target = "university", expression = "java(student.getUniversity().getName())")
    @Mapping(target = "achievements",
            expression = "java(student.getAchievements().stream().map(Achievement::getName).toList())")
    @Mapping(target = "projects",
            expression = "java(student.getProjects().stream().map(Project::getName).toList())")
    StudentDto toFullDto(Student student);

    @Mapping(target = "university", expression = "java(student.getUniversity().getName())")
    @Mapping(target = "achievements", ignore = true)
    @Mapping(target = "projects", ignore = true)
    StudentDto toStudentCard(Student student);

    @AfterMapping
    default void mapAdditionalInfo(@MappingTarget Student student,
                                   StudentDto studentDto,
                                   @Context UniversityRepository universityRepository,
                                   @Context AchievementRepository achievementRepository) {
        student.setUniversity(universityRepository.findByName(studentDto.university())
                .orElseThrow(NoSuchElementException::new));

        student.setAchievements(studentDto.achievements().stream()
                .map(ach -> (achievementRepository.findByName(ach))
                        .orElseThrow(NoSuchElementException::new))
                .collect(Collectors.toSet()));
    }
}
