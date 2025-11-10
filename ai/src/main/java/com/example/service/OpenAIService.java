package com.example.service;

import org.springframework.stereotype.Service;

@Service
public interface OpenAIService {
    String getAnswer(String question);
}
