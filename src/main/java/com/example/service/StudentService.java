package com.example.service;

import com.example.model.Student;
import com.example.repository.StudentRepository;
import io.micronaut.json.tree.JsonNode;
import io.micronaut.serde.ObjectMapper;
import jakarta.inject.Inject;

import java.util.Map;

public class StudentService {
    @Inject
    StudentRepository studentRepository;

}
