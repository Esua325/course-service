package com.aptech.courseservice.controller;

import com.aptech.courseservice.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CourseViewController {

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("count", courseRepository.count());
        return "courses";
    }
}
