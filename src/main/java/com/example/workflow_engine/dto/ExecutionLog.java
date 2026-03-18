package com.example.workflow_engine.dto;

public class ExecutionLog {

    private String message;

    public ExecutionLog(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}