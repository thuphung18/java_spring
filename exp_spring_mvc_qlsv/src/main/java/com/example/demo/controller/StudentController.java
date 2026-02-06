package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import org.apache.catalina.mbeans.SparseUserDatabaseMBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.context.Lifecycle;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("students")
public class StudentController {
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @GetMapping("index")
    public String getAll(Model model)
    {
         List<Student> lst=studentService.findAll();
         model.addAttribute("students",lst);
         return "index";

    }
    @GetMapping
    public String redirectToIndex() {
        return "redirect:/students/index";
    }
    @GetMapping("/new")
    public String showForm(Model model)
    {
        model.addAttribute("student",new Student());
        return "/form";
    }
    @PostMapping
    public String saveStudent(@ModelAttribute("student") Student student)
    {
        studentService.save(student);
        return "redirect:/students/index";
    }
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable int id, Model model)
    {
        Student student=studentService.findById(id);
        model.addAttribute("student",student);
        return "form";
    }
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id)
    {
        studentService.deleteById(id);
        return "redirect:/students/index";
    }
    @GetMapping("/detail/{id}")
    public String deatilStudent(@PathVariable int id, Model model)
    {
        Student student=studentService.findById(id);
        model.addAttribute("student",student);
        return "detail";
    }

}
