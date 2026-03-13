package _5.IkazeDivin.VehicleInsuranceManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Agent;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.AgentRepository;


@Service
public class AgentService {

    @Autowired
    private AgentRepository agentRepo;

    
    public String saveAgent(Agent agent) {
        
        if (agentRepo.existsByEmployeeCode(agent.getEmployeeCode())) {
            return "An agent with this employee code already exists.";
        }
        
        if (agentRepo.existsByEmail(agent.getEmail())) {
            return "An agent with this email already exists.";
        }
        agentRepo.save(agent);
        return "Agent registered successfully.";
    }

    public List<Agent> getAllAgents() {
        return agentRepo.findAll();
    }
}
