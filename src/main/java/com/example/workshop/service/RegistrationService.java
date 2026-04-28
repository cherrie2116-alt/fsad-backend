package com.example.workshop.service;

import com.example.workshop.model.Registration;
import com.example.workshop.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository repo;

    public Registration register(Registration reg) {
        return repo.save(reg);
    }
}