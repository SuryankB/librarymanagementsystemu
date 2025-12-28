package com.suryank.project.project;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // HOME PAGE (LIST + FORM)
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", service.getAll());
        model.addAttribute("student", new Student());
        return "index";
    }

    // SAVE OR UPDATE
    @PostMapping("/save")
    public String save(@ModelAttribute Student student) {
        service.save(student);
        return "redirect:/";
    }

    // DELETE RECORD
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.deleteById(id);
        return "redirect:/";
    }

    // EDIT RECORD (LOAD DATA INTO FORM)
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {

        Student student = service.getById(id);

        if (student == null) {
            return "redirect:/";
        }

        model.addAttribute("student", student);
        model.addAttribute("students", service.getAll());

        return "index";
    }
}
