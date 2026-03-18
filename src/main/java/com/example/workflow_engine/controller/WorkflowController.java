package com.example.workflow_engine.controller;

import com.example.workflow_engine.dto.ExecutionResponse;
import com.example.workflow_engine.service.WorkflowExecutorService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/execute")
@CrossOrigin(origins = "*")
public class WorkflowController {

    private final WorkflowExecutorService executorService;

    public WorkflowController(WorkflowExecutorService executorService) {
        this.executorService = executorService;
    }

    @PostMapping("/workflow-engine/frontend/index.html")
    public ExecutionResponse execute(@RequestBody Map<String, Object> inputData) {
        return executorService.executeWorkflow(inputData);
    }
}