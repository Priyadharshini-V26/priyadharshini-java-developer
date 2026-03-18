package com.example.workflow_engine.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Workflow {

    @Id
    @GeneratedValue
    private UUID id;

    private String name;

    private int version;

    private boolean isActive;

    @Column(columnDefinition = "TEXT")
    private String inputSchema;

    private UUID startStepId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist(){
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate(){
        updatedAt = LocalDateTime.now();
    }

    // getters and setters
}