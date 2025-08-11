package ru.mkenopsia.ormstudy.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mkenopsia.ormstudy.dto.StudentDto;
import ru.mkenopsia.ormstudy.mapper.StudentMapper;
import ru.mkenopsia.ormstudy.model.Student;
import ru.mkenopsia.ormstudy.repository.AchievementRepository;
import ru.mkenopsia.ormstudy.repository.ProjectRepository;
import ru.mkenopsia.ormstudy.repository.StudentRepository;
import ru.mkenopsia.ormstudy.repository.UniversityRepository;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final UniversityRepository universityRepository;
    private final AchievementRepository achievementRepository;
    private final ProjectRepository projectRepository;
    private final StudentMapper studentMapper;

    @Transactional
    public void save(StudentDto studentDto) {
//        Student student = studentMapper.toEntity(studentDto);

//        student.setName(studentDto.name());
//        student.setSurname(studentDto.surname());
//        student.setAge(studentDto.age());
//        student.setCourse(studentDto.course());
//
//        University university = this.universityRepository.findByName(studentDto.university())
//                .orElseThrow(NoSuchElementException::new);
//        List<Achievement> achievements = new ArrayList<>();
//        for(String ach : studentDto.achievements()) {
//            achievements.add(this.achievementRepository.findByName((ach))
//                    .orElseThrow(NoSuchElementException::new));
//        }
//
//        List<Project> projects = new ArrayList<>();
//        for(String proj : studentDto.projects()) {
//            projects.add(this.projectRepository.findByName((proj))
//                    .orElseThrow(NoSuchElementException::new));
//        }
//
//        student.setUniversity(university);
//        student.setAchievements(achievements);
//        student.setProjects(projects);

//        this.studentRepository.save(student);
    }

    @Transactional(readOnly = true)
    public StudentDto findStudentByName(String name) {
        Student student = this.studentRepository.findByName(name)
                .orElseThrow(() -> new NoSuchElementException("Студент не найден"));

        return studentMapper.toStudentCard(student);
    }
}
