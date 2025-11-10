package com.example.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Component
@FeignClient(name = "STUDENT")
public interface StudentClient {

    @GetMapping("/students")
    List<Map<String, Object>> getAllStudents();
}
