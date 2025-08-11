package ru.mkenopsia.ormstudy.dto;

import ru.mkenopsia.ormstudy.model.University;

import java.util.List;

public record StudentDto(String name,
                         String surname,
                         Integer age,
                         Integer course,
                         String university,
                         List<String> achievements,
                         List<String> projects)
{ }
