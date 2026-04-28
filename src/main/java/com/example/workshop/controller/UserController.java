package com.example.workshop.controller;

import com.example.workshop.model.Registration;
import com.example.workshop.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private RegistrationService service;

    @PostMapping("/register")
    public Registration register(@RequestBody Registration reg) {
        return service.register(reg);
    }
}