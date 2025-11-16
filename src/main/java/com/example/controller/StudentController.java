package com.example.controller;

import com.example.model.Student;
import com.example.model.StudentPatchDTO;
import com.example.repository.StudentRepository;
import io.micronaut.http.annotation.*;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.inject.Inject;

import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;



@Controller("/student")
public class StudentController {

    @Inject
    StudentRepository studentRepository;
    @Post("/add")
    public String addStudent(@Body Student stu){
        studentRepository.save(stu);
        return "Student has been added to the database";
    }

    @Get("/allstudent")
    public List<Student> getAllStudent(){
        List<Student> student =new ArrayList<Student>();
        student = studentRepository.findAll();
        return student;
    }
    @Get("/giveId/{id}")
    public Optional<Student> getStudentById(@PathVariable int id){
        return studentRepository.findById(id);
    }
    @Put("/Update")
    public String updateStudent(@Body Student stu){
        if(studentRepository.findById(stu.id()).isPresent()){
            studentRepository.save(stu);
            return "Student has been updated";
        }else{
            return "Student not found";
        }

    }

    @Patch("/patch/{id}")
    public String patchStudent(@PathVariable int id, @Body StudentPatchDTO data) {

        if (studentRepository.findById(id).isEmpty()) {
            return "Student not found";
        } else {
            Student student = studentRepository.findById(id).get();
            String firstName=data.firstName()!=null?data.firstName():student.firstName();
            String lastName=data.lastName()!=null?data.lastName():student.lastName();
            Integer age = data.age()!=null? data.age():student.age();
            student=new Student(id,firstName,lastName,age);
            studentRepository.save(student);
            return "Student data updated";
        }


    }

}
