package edu.binghamton.studentregistrationsystem.controller;

import edu.binghamton.studentregistrationsystem.model.Student;
import edu.binghamton.studentregistrationsystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public String viewStudents(Model model){
        model.addAttribute("studentsList", studentService.getAllStudents());
        return "students";
    }

    @GetMapping("/addStudent")
    public String addStudent(Model model){
        Student student = Student.builder().build();
        model.addAttribute("student", student);
        return "addStudent";
    }




}

