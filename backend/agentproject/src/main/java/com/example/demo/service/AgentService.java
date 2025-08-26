package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.AgentRepository;
import com.example.demo.dao.RoleRepository;
import com.example.demo.model.Agent;
import com.example.demo.model.Role;

import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.HashSet;

@Service
public class AgentService {

    @Autowired
    private AgentRepository agentRepository;

    @Autowired
    private RoleRepository roleRepository;

    public List<Agent> getAllAgents() {
        return agentRepository.findAll();
    }


    public Agent createAgent(Agent agent) {

        agent.setUserId(generateUserId());

        Set<Role> roles = new HashSet<>();

        if (agent.getRoles() == null || agent.getRoles().isEmpty()) {
         
            Role defaultRole = roleRepository.findByName("ROLE_USER");
            roles.add(defaultRole);
        } else {
          
            for (Role r : agent.getRoles()) {
                Role roleEntity = roleRepository.findByName(r.getName());
                if (roleEntity != null) {
                    roles.add(roleEntity);
                }
            }
        }

        agent.setRoles(roles);
        agent.setActive(true);

        return agentRepository.save(agent);
    }


    public Agent updateAgent(String userId, Agent agentDetails) {
        Agent agent = agentRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        // Only update if the field is not null
        if (agentDetails.getFullName() != null) agent.setFullName(agentDetails.getFullName());
        if (agentDetails.getEmail() != null) agent.setEmail(agentDetails.getEmail());
        if (agentDetails.getGender() != null) agent.setGender(agentDetails.getGender());
        if (agentDetails.getDateOfBirth() != null) agent.setDateOfBirth(agentDetails.getDateOfBirth());
        if (agentDetails.getLastLogin() != null) agent.setLastLogin(agentDetails.getLastLogin());
        if (agentDetails.getUserInfo() != null) agent.setUserInfo(agentDetails.getUserInfo());
        if (agentDetails.getUserAddress() != null) agent.setUserAddress(agentDetails.getUserAddress());
        if (agentDetails.getActive() != null) agent.setActive(agentDetails.getActive());
        if (agentDetails.getRoles() != null && !agentDetails.getRoles().isEmpty()) {
            agent.setRoles(agentDetails.getRoles());
        }

        return agentRepository.save(agent);
    }


   
    public void deleteAgent(String userId) {
        agentRepository.deleteById(userId);
    }

    private String generateUserId() {
        Random random = new Random();
        String letters = "";
        for (int i = 0; i < 2; i++) {
            letters += (char) (random.nextInt(26) + (i % 2 == 0 ? 'A' : 'a'));
        }
        int numbers = random.nextInt(89999) + 10000;
        return letters + numbers;
    }
}
