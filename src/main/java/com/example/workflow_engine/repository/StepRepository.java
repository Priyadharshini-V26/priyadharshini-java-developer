package com.example.workflow_engine.repository;

import com.example.workflow_engine.entity.Step;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface StepRepository extends JpaRepository<Step, UUID> {

    List<Step> findByWorkflow_Id(UUID workflowId);
}