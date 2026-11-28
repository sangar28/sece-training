package com.example.day4_miniproject.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Data
@AllArgsConstructor
public class Course {

    @Id
    private String courseId;
    private String courseName;

    private int courseDurationInWeeks;
    private String Trainer;
}
