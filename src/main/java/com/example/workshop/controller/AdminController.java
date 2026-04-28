package com.example.workshop.controller;

import com.example.workshop.model.Workshop;
import com.example.workshop.service.WorkshopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private WorkshopService service;

    @PostMapping("/workshop")
    public Workshop createWorkshop(@RequestBody Workshop workshop) {
        return service.createWorkshop(workshop);
    }

    @GetMapping("/workshops")
    public List<Workshop> getAll() {
        return service.getAllWorkshops();
    }
}