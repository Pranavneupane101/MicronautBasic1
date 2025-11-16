package com.example.repository;

import com.example.model.Student;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.repository.CrudRepository;
@Repository
public interface StudentRepository extends CrudRepository<Student,Integer> {

}
