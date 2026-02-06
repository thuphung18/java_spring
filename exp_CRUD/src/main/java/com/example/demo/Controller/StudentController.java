package com.example.demo.Controller;

import com.example.demo.Repository.StudentRepository;
import com.example.demo.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @GetMapping
    public String getAll(Model model)
    {
        List<Student> list=studentRepository.findAll();
        model.addAttribute("students", list);

        return "index";
    }
    @PostMapping
    public Student saveStudent(@RequestBody Student student)
    {
        return studentRepository.save(student);
    }

}
