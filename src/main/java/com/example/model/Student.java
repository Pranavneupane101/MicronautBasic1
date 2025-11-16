package com.example.model;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;


@Serdeable
@Entity

public record Student(
        @Id
        @GeneratedValue
        int id,
        String firstName,
        String lastName,
        Integer age) {

}
