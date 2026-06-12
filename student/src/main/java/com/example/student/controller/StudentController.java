package com.example.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.student.entity.Student;
import com.example.student.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    StudentService service;

    // home page
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("students",
                service.getAllStudents());

        return "index";
    }

    // save
    @PostMapping("/save")
    public String save(Student s) {

        service.saveStudent(s);

        return "redirect:/";
    }

    // delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {

        service.deleteStudent(id);

        return "redirect:/";
    }

    // edit
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id,
                       Model model) {

        model.addAttribute("student",
                service.getStudent(id));

        return "edit";
    }

    // update
    @PostMapping("/update")
    public String update(Student s) {

        service.saveStudent(s);

        return "redirect:/";
    }
}