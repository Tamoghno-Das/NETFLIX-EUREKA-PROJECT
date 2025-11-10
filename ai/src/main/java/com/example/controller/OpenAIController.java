package com.example.controller;

import com.example.service.OpenAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OpenAIController {

    //@Autowired
    private OpenAIService openAIService;

    @GetMapping
    public String promt()
    {
        return openAIService.getAnswer("What is your name?");
    }
}
