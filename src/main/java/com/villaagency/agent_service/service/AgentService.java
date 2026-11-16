package com.villaagency.agent_service.service;

import com.villaagency.agent_service.dto.AgentRequest;
import com.villaagency.agent_service.entity.Agent;
import com.villaagency.agent_service.exception.ResourceNotFoundException;
import com.villaagency.agent_service.repository.AgentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgentService {
    private final AgentRepository repository;

    public AgentService(AgentRepository repository) {
        this.repository = repository;
    }

    public List<Agent> getAllAgents() {
        return repository.findAll();
    }

    public Agent getAgentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agent not found with id: " + id));
    }

    public Agent createAgent(AgentRequest request) {
        Agent agent = new Agent();
        agent.setName(request.getName());
        agent.setEmail(request.getEmail());
        agent.setContactNumber(request.getContactNumber());
        agent.setSpecialization(request.getSpecialization());
        agent.setAssignedPropertyCount(
                request.getAssignedPropertyCount() != null ? request.getAssignedPropertyCount() : 0
        );
        return repository.save(agent);
    }

    public Agent updateAgent(Long id, AgentRequest request) {
        Agent existing = getAgentById(id);
        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setContactNumber(request.getContactNumber());
        existing.setSpecialization(request.getSpecialization());
        if (request.getAssignedPropertyCount() != null) {
            existing.setAssignedPropertyCount(request.getAssignedPropertyCount());
        }
        return repository.save(existing);
    }

    public Agent adjustAssignedPropertyCount(Long id, int delta) {
        Agent existing = getAgentById(id);
        int current = existing.getAssignedPropertyCount() != null ? existing.getAssignedPropertyCount() : 0;
        existing.setAssignedPropertyCount(Math.max(0, current + delta));
        return repository.save(existing);
    }

    public void deleteAgent(Long id) {
        Agent existing = getAgentById(id);
        repository.delete(existing);
    }
}
