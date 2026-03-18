package com.example.workflow_engine.service;

import com.example.workflow_engine.entity.Step;
import com.example.workflow_engine.entity.Workflow;
import com.example.workflow_engine.repository.StepRepository;
import com.example.workflow_engine.repository.WorkflowRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class StepService {

    private final StepRepository stepRepository;
    private final WorkflowRepository workflowRepository;

    public StepService(StepRepository stepRepository,
                       WorkflowRepository workflowRepository) {
        this.stepRepository = stepRepository;
        this.workflowRepository = workflowRepository;
    }

    public Step createStep(UUID workflowId, Step step) {

        Workflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new RuntimeException("Workflow not found"));

        step.setWorkflow(workflow);

        return stepRepository.save(step);
    }

    public List<Step> getSteps(UUID workflowId) {
        return stepRepository.findByWorkflow_Id(workflowId);
    }
}