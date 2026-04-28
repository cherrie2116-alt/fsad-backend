package com.example.workshop.service;

import com.example.workshop.model.Workshop;
import com.example.workshop.repository.WorkshopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkshopService {

    @Autowired
    private WorkshopRepository repo;

    public Workshop createWorkshop(Workshop workshop) {
        return repo.save(workshop);
    }

    public List<Workshop> getAllWorkshops() {
        return repo.findAll();
    }
}