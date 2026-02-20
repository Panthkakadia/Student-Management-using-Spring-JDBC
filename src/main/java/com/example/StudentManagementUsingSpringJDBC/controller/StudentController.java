package com.example.StudentManagementUsingSpringJDBC.controller;

import com.example.StudentManagementUsingSpringJDBC.dao.StudentDAO;
import com.example.StudentManagementUsingSpringJDBC.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentDAO studentDAO;

    // Show all students
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentDAO.findAll());
        return "students/list";
    }

    // Show add form
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "students/add";
    }

    // Save new student
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student) {
        studentDAO.save(student);
        return "redirect:/students";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("student", studentDAO.findById(id));
        return "students/edit";
    }

    // Update student
    @PostMapping("/update")
    public String updateStudent(@ModelAttribute Student student) {
        studentDAO.update(student);
        return "redirect:/students";
    }

    // Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentDAO.delete(id);
        return "redirect:/students";
    }
}
