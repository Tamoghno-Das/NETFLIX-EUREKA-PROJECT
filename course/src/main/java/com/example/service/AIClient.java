package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Service
@FeignClient(name = "AI")
public interface AIClient
{
    @GetMapping("/ai")
    public String promt();
}
