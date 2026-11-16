package com.villaagency.agent_service.repository;

import com.villaagency.agent_service.entity.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgentRepository extends JpaRepository<Agent, Long> {

}
