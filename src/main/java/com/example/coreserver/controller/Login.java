package com.example.coreserver.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
//@PreAuthorize("hasRole('ADMIN')")
public class Login {

    @GetMapping("/test")
    public String login(){
        return "Login successful";
    }
}
