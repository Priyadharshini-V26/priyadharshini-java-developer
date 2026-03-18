package com.example.workflow_engine.controller;
import com.example.workflow_engine.entity.Step;
import com.example.workflow_engine.service.StepService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
@RestController
@RequestMapping("/steps")
@CrossOrigin(origins = "*")
public class StepController {

    private final StepService stepService;

    public StepController(StepService stepService) {
        this.stepService = stepService;
    }

    @PostMapping("/{workflowId}")
    public Step createStep(@PathVariable UUID workflowId,
                           @RequestBody Step step) {
        return stepService.createStep(workflowId, step);
    }

    @GetMapping("/{workflowId}")
    public List<Step> getSteps(@PathVariable UUID workflowId) {
        return stepService.getSteps(workflowId);
    }
}