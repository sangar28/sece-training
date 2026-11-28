package com.example.day4_miniproject.Repository;

import com.example.day4_miniproject.Model.Course;
import com.example.day4_miniproject.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, String> {

}
