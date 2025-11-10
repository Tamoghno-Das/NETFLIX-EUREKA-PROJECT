package com.example.Controller;

import com.example.entity.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @GetMapping
    public List<Student> getAllStudents()
    {
        return List.of
                (new Student(1,"Tamoghno","Java")
                ,new Student(2,"Tamoghno","Java")
                ,new Student(3,"Tamoghno","Java")
                ,new Student(4,"Tamoghno","Java"));
    }

}
