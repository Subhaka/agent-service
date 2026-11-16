package com.villaagency.agent_service.controller;

import com.villaagency.agent_service.dto.AgentRequest;
import com.villaagency.agent_service.entity.Agent;
import com.villaagency.agent_service.service.AgentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agents")
@CrossOrigin(origins = "*")
public class AgentController {
  private final AgentService service;

    public AgentController(AgentService service) {
        this.service = service;
    }
    @GetMapping
    public List<Agent> getAll() {
        return service.getAllAgents();
    }

    @GetMapping("/{id}")
    public Agent getById(@PathVariable Long id) {
        return service.getAgentById(id);
    }

    @PostMapping
    public ResponseEntity<Agent> create(@RequestBody AgentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createAgent(request));
    }

    @PutMapping("/{id}")
    public Agent update(@PathVariable Long id, @RequestBody AgentRequest request) {
        return service.updateAgent(id, request);
    }

    @PatchMapping("/{id}/property-count")
    public Agent updatePropertyCount(@PathVariable Long id, @RequestParam int delta) {
        return service.adjustAssignedPropertyCount(id, delta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteAgent(id);
        return ResponseEntity.noContent().build();
    }
}
