package com.example.controller;

import com.example.service.AIClient;
import com.example.service.StudentClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private final StudentClient studentClient;
    private final AIClient aiClient;

    public CourseController(StudentClient studentClient, AIClient aiClient) {
        this.studentClient = studentClient;
        this.aiClient = aiClient;
    }

    @GetMapping("/students")
    public List<Map<String, Object>> getStudentsFromStudentService() {
        return studentClient.getAllStudents();
    }

    @GetMapping
    public String getCourseInfo() {
        return "Course Service is working!";
    }

    @GetMapping("/ai")
    public String getAiControlller() {
        return aiClient.promt();
    }
}
