package com.example.demo_day_3.Service;

import com.example.demo_day_3.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    static List<Student> array = new ArrayList<>(
            List.of(new Student(1,"Sangar", 21),
                    new Student(2,"chandru", 27),
                    new Student(3,"chadrika", 42),
                    new Student(4,"sakthivel", 56))
    );

    public static String createStudent(Student student)
    {
        array.add(student);
        return "success";
    }

    public static Student getStudentById(int id) {

        for(Student s: array)
        {
            if(s.getId() == id)
            {
                return s;
            }
        }
        return new Student();
    }

    public static String changeStudent(Student student) {

        for(int i = 0; i < array.size(); i++)
        {
            if(array.get(i).getId() == student.getId())
            {
                array.set(i, student);
                return "Changed";
            }
        }
        return "error";
    }
}
