package com.example.demo.Service;

import com.example.demo.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class StudentService {
    @Autowired
    private StudentService studentService;

    public StudentService(StudentService studentService) {
        this.studentService = studentService;
    }
    public List<Student> getAll()
    {
     return studentService.getAll();
    }
    public Student save(Student student)
    {
        return studentService.save(student);
    }
}
