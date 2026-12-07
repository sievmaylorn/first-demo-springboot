package com.example.demo_testing.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo_testing.entity.Student;

@Service
public class StudentService {

    private List<Student> students = new ArrayList<>();  //នេះមានន័យថា យើងប្រើ ArrayList ដើម្បីរក្សាទុក Student Data នៅក្នុង Memory (RAM) របស់ Server។
    //ArrayList រក្សាទុក Data ក្នុង RAM ដូច្នេះវាបាត់ពេល Server Restart។

    public StudentService() {
        students.add(new Student(1L, "May", "may@gmail.com"));
        students.add(new Student(2L, "Dara", "dara@gmail.com"));
        students.add(new Student(3L,"Sopheak", "sopheak@gmail.com"));
    }

    // Get all students
    public List<Student> getAllStudents() {
        return students;
    }

    // Add student
    public Student addStudent(Student student) {
        long newId = students.stream()
                .mapToLong(Student::getId)
                .max()
                .orElse(0) + 1;

        student.setId(newId);
        students.add(student);

        return student;
    }

    // Get Student by ID
    public Student getStudentById(Long id) {

    return students.stream()
            .filter(student -> student.getId().equals(id))
            .findFirst()
            .orElse(null);
}
}