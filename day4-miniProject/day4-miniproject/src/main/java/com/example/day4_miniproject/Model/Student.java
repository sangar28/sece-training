package com.example.day4_miniproject.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    private String userName;
    private String userEmail;

    public Student(String userName, String userEmail, String courseName) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.courseName = courseName;
    }

    private String courseName;
}
