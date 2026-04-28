package com.example.workshop.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Workshop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String date;
    private String trainer;
}