package com.example.workflow_engine.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Step {

    @Id
    @GeneratedValue
    private UUID id;

    // 🔗 Each step belongs to a workflow
    @ManyToOne
    @JoinColumn(name = "workflow_id")
    private Workflow workflow;

    private String name;

    private String stepType;

    private int stepOrder;

    @Column(columnDefinition = "TEXT")
    private String metadata;

    // 🔗 Next step connection (IMPORTANT for workflow flow)
    @ManyToOne
    @JoinColumn(name = "next_step_id")
    private Step nextStep;

    // ✅ Getters and Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Workflow getWorkflow() {
        return workflow;
    }

    public void setWorkflow(Workflow workflow) {
        this.workflow = workflow;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStepType() {
        return stepType;
    }

    public void setStepType(String stepType) {
        this.stepType = stepType;
    }

    public int getStepOrder() {
        return stepOrder;
    }

    public void setStepOrder(int stepOrder) {
        this.stepOrder = stepOrder;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public Step getNextStep() {
        return nextStep;
    }

    public void setNextStep(Step nextStep) {
        this.nextStep = nextStep;
    }
}