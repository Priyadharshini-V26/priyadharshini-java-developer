package com.example.workflow_engine.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ExecutionResponse {

    private String workflowName;
    private String status;
    private List<String> steps;
    private List<String> logs;
    private String timestamp;

    public ExecutionResponse(String workflowName, List<String> steps, List<String> logs) {
        this.workflowName = workflowName;
        this.steps = steps;
        this.logs = logs;
        this.status = "COMPLETED";
        this.timestamp = LocalDateTime.now().toString();
    }

    public String getWorkflowName() {
        return workflowName;
    }

    public void setWorkflowName(String workflowName) {
        this.workflowName = workflowName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<String> getSteps() {
        return steps;
    }

    public void setSteps(List<String> steps) {
        this.steps = steps;
    }

    public List<String> getLogs() {
        return logs;
    }

    public void setLogs(List<String> logs) {
        this.logs = logs;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}