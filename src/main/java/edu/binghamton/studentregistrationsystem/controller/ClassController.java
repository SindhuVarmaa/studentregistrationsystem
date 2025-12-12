package edu.binghamton.studentregistrationsystem.controller;

import edu.binghamton.studentregistrationsystem.model.Class;
import edu.binghamton.studentregistrationsystem.service.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ClassController {

    @Autowired
    private ClassService classService;

    @GetMapping("/classes")
    public String viewClasses(Model model) {
        List<Class> classList = classService.getAllClasses(); // Call on instance of ClassService
        model.addAttribute("classList", classList);
        return "classes";
    }


}
