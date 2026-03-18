package com.example.workflow_engine.repository;

import com.example.workflow_engine.entity.Rule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RuleRepository extends JpaRepository<Rule, UUID> {

}