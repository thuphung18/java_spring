package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public List<Student> findAll()
    {
        return studentRepository.findAll();
    }
    public Student findById(int id)
    {
        return studentRepository.findById(id).orElse(null );
    }
    public Student save(Student student)
    {
        return  studentRepository.save(student);
    }
    public void deleteById(int id)
    {
        studentRepository.deleteById(id);
    }
}
