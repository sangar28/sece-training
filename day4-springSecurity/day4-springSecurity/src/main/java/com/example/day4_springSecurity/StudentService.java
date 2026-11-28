package com.example.day4_springSecurity;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

     static List<Student> students = new ArrayList<>();
    public static String addStudent(Student student) {
        students.add(student);
        return "added";
    }

    public static String updateName(Student student) {

        for(int i = 0; i < students.size(); i++)
        {
            if(students.get(i).id == student.id)
            {
                students.get(i).name = student.name;
            }
        }
        return "success";
    }

    public static String deleteStudent(int id) {
        for(int i = 0; i < students.size(); i++)
        {
            if(students.get(i).id == id)
            {
                students.remove(i);
            }
        }
        return "deleted";
    }
}
