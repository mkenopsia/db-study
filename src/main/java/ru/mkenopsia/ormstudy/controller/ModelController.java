package ru.mkenopsia.ormstudy.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mkenopsia.ormstudy.dto.AchievementDto;
import ru.mkenopsia.ormstudy.dto.ProjectDto;
import ru.mkenopsia.ormstudy.dto.StudentDto;
import ru.mkenopsia.ormstudy.dto.UniversityDto;
import ru.mkenopsia.ormstudy.mapper.StudentMapper;
import ru.mkenopsia.ormstudy.model.Achievement;
import ru.mkenopsia.ormstudy.model.Project;
import ru.mkenopsia.ormstudy.model.Student;
import ru.mkenopsia.ormstudy.model.University;
import ru.mkenopsia.ormstudy.repository.AchievementRepository;
import ru.mkenopsia.ormstudy.repository.ProjectRepository;
import ru.mkenopsia.ormstudy.repository.StudentRepository;
import ru.mkenopsia.ormstudy.repository.UniversityRepository;
import ru.mkenopsia.ormstudy.service.StudentService;

import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
public class ModelController {

    private final UniversityRepository universityRepository;
    private final AchievementRepository achievementRepository;
    private final ProjectRepository projectRepository;
    private final StudentRepository studentRepository;
    private final StudentService studentService;
    private final StudentMapper studentMapper;

    @PostMapping("/student")
    public ResponseEntity<StudentDto> addStudent(@RequestBody StudentDto studentDto) {
        Student student = studentMapper.toEntity(studentDto, universityRepository, achievementRepository);

        this.studentRepository.save(student);

        return ResponseEntity.ok(studentDto);
    }

    @GetMapping("/student")
    public ResponseEntity<StudentDto> getStudent(@RequestBody StudentDto studentDto) {
        StudentDto student = this.studentService.findStudentByName(studentDto.name());

        return ResponseEntity.ok(student);
    }

    @GetMapping("/fullStudent")
    public ResponseEntity<Student> getFullStudent(@RequestBody StudentDto studentDto) {
        Student student = this.studentRepository.getStudentWithAchievementsAndProjectsByName(studentDto.name())
                .orElseThrow(() -> new NoSuchElementException("Нет студента"));

        return ResponseEntity.ok(student);
    }

    @PostMapping("/university")
    public ResponseEntity<UniversityDto> addStudent(@RequestBody UniversityDto universityDto) {
        University university = new University();
        university.setName(universityDto.name());
        university.setCity(universityDto.city());

        this.universityRepository.save(university);

        return ResponseEntity.ok(universityDto);
    }

    @PostMapping("/achievement")
    public ResponseEntity<AchievementDto> addStudent(@RequestBody AchievementDto achievementDto) {
        Achievement achievement = new Achievement();
        achievement.setName(achievementDto.name());

        this.achievementRepository.save(achievement);

        return ResponseEntity.ok(achievementDto);
    }

    @GetMapping("/achievement")
    public ResponseEntity<Achievement> getAchievemnt(@RequestBody AchievementDto achievementDto) {

        var achievement = this.achievementRepository.findByName(achievementDto.name()).get();

        return ResponseEntity.ok(achievement);
    }

    @PostMapping("/project")
    public ResponseEntity<ProjectDto> addStudent(@RequestBody ProjectDto projectDto) {
        Project project = new Project();
        project.setName(projectDto.name());
        project.setStudent(this.studentRepository.findByName(projectDto.student())
                .orElseThrow(NoSuchElementException::new));

        this.projectRepository.save(project);

        return ResponseEntity.ok(projectDto);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ProblemDetail> handleException(NoSuchElementException exception) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,
                "Не найдено " + exception.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problemDetail);
    }
}
