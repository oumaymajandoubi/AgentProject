package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Agent;
import com.example.demo.service.AgentService;

@RestController
@RequestMapping("/api/v1")
public class AgentController {

    @Autowired
    private AgentService agentService;

    @GetMapping("/agents")
    public List<Agent> getAllAgents() {
        return agentService.getAllAgents();
    }

    @PostMapping("/agent")
    public Agent createAgent(@RequestBody Agent agent) {
        return agentService.createAgent(agent);
    }

    @PutMapping("/{userId}")
    public Agent updateAgent(@PathVariable("userId") String userId, @RequestBody Agent agent) {
        return agentService.updateAgent(userId, agent);
    }

    @DeleteMapping("/{userId}")
    public String deleteAgent(@PathVariable("userId") String userId) {
        agentService.deleteAgent(userId);
        return "Agent deleted successfully!";
    }
}
