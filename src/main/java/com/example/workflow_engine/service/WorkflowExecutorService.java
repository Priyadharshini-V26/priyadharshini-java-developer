package com.example.workflow_engine.service;

import com.example.workflow_engine.dto.ExecutionResponse;
import com.example.workflow_engine.entity.Rule;
import com.example.workflow_engine.entity.Step;
import com.example.workflow_engine.repository.RuleRepository;
import com.example.workflow_engine.repository.StepRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class WorkflowExecutorService {

    private final RuleRepository ruleRepository;
    private final StepRepository stepRepository;

    public WorkflowExecutorService(RuleRepository ruleRepository,
                                   StepRepository stepRepository) {
        this.ruleRepository = ruleRepository;
        this.stepRepository = stepRepository;
    }

    public ExecutionResponse executeWorkflow(Map<String, Object> inputData) {

        List<String> steps = new ArrayList<>();
        List<String> logs = new ArrayList<>();

        steps.add("Start");
        logs.add("Workflow started");

        List<Rule> rules = ruleRepository.findAll();

        boolean matched = false;

        for (Rule rule : rules) {

            boolean result = evaluateCondition(rule.getConditionExpression(), inputData);

            logs.add("Checking rule: " + rule.getConditionExpression() + " → " + result);

            if (result) {
                UUID nextStepId = rule.getNextStepId();

                Step nextStep = stepRepository.findById(nextStepId)
                        .orElseThrow(() -> new RuntimeException("Step not found"));

                steps.add(nextStep.getName());
                logs.add("Moving to: " + nextStep.getName());
                matched = true;
                break;
            }
        }

        if (!matched) {
            logs.add("No matching rule found");
        }

        logs.add("Workflow completed");

        return new ExecutionResponse("Expense Approval", steps, logs);
    }

    private boolean evaluateCondition(String condition, Map<String, Object> input) {

        condition = condition.trim();

        if (condition.contains(">=")) {
            String[] parts = condition.split(">=");
            String field = parts[0].trim();
            long value = Long.parseLong(parts[1].trim());
            long inputValue = Long.parseLong(input.get(field).toString());
            return inputValue >= value;

        } else if (condition.contains("<=")) {
            String[] parts = condition.split("<=");
            String field = parts[0].trim();
            long value = Long.parseLong(parts[1].trim());
            long inputValue = Long.parseLong(input.get(field).toString());
            return inputValue <= value;

        } else if (condition.contains(">")) {
            String[] parts = condition.split(">");
            String field = parts[0].trim();
            long value = Long.parseLong(parts[1].trim());
            long inputValue = Long.parseLong(input.get(field).toString());
            return inputValue > value;

        } else if (condition.contains("<")) {
            String[] parts = condition.split("<");
            String field = parts[0].trim();
            long value = Long.parseLong(parts[1].trim());
            long inputValue = Long.parseLong(input.get(field).toString());
            return inputValue < value;
        }

        return false;
    }
}