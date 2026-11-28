package com.example.day4_miniproject.Service;

import com.example.day4_miniproject.Model.Course;
import com.example.day4_miniproject.Model.Student;
import com.example.day4_miniproject.Repository.CourseRepository;
import com.example.day4_miniproject.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    CourseRepository courseRepository;

    @Autowired
    StudentRepository studentRepository;
    public List<Course> getStudent() {
        return courseRepository.findAll();
    }

    public List<Student> getStudentlist() {
        return studentRepository.findAll();
    }

    public String addStudent(String userName, String userEmail, String courseName) {
        Student studentRegister=new Student(userName,userEmail,courseName);
        studentRepository.save(studentRegister);
        return "done";
    }


    public String updateStudent(int id, Student student) {
        Optional<Student> existingStudent = studentRepository.findById(id);

        if(existingStudent.isPresent())
        {
            Student student1 = existingStudent.get();
            student1.setId(student.getId());
            student1.setUserName(student.getUserName());
            student1.setCourseName(student.getCourseName());
            student1.setUserEmail(student.getUserEmail());
            studentRepository.save(student1);
        }
        return "updated";
    }


    public String deleteStudent(int id) {
        if (studentRepository.existsById(id))
        {
            studentRepository.deleteById(id);
            return "deleted";
        }
        return "error";
    }
}
