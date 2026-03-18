package com.example.workflow_engine.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class WorkflowInstance {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    private Workflow workflow;

    private String status;

    // getters and setters
}