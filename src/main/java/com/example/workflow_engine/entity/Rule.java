package com.example.workflow_engine.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "rule")
public class Rule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // 🔥 matches DB column step_id
    @Column(name = "step_id")
    private UUID stepId;

    // 🔥 matches DB column condition_expression
    @Column(name = "condition_expression")
    private String conditionExpression;

    // 🔥 FIXED: matches DB column next_step_id
    @Column(name = "next_step_id")
    private UUID nextStepId;

    // 🔥 required for rule priority
    private int priority;

    // ================= GETTERS & SETTERS =================

    public int getId() {
        return id;
    }

    public UUID getStepId() {
        return stepId;
    }

    public void setStepId(UUID stepId) {
        this.stepId = stepId;
    }

    public String getConditionExpression() {
        return conditionExpression;
    }

    public void setConditionExpression(String conditionExpression) {
        this.conditionExpression = conditionExpression;
    }

    public UUID getNextStepId() {
        return nextStepId;
    }

    public void setNextStepId(UUID nextStepId) {
        this.nextStepId = nextStepId;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }
}