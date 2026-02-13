package com.example.taskmangement.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    private String priority;  // LOW, MEDIUM, HIGH
    private String status;    // PENDING, COMPLETED

    private LocalDate dueDate;

    @ManyToOne
    private User user;
}
