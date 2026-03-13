package _5.IkazeDivin.VehicleInsuranceManagementSystem.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Customer;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Policy;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Vehicle;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.CustomerRepository;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.PolicyRepository;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.VehicleRepository;


@Service
public class PolicyService {

    @Autowired
    private PolicyRepository policyRepo;

    @Autowired
    private CustomerRepository customerRepo;

    @Autowired
    private VehicleRepository vehicleRepo;


    public String savePolicy(Policy policy, String customerId, String vehicleId) {
        
        if (policyRepo.existsByPolicyNumber(policy.getPolicyNumber())) {
            return "A policy with this policy number already exists.";
        }
        if (customerId != null) {
            Customer customer = customerRepo.findById(UUID.fromString(customerId)).orElse(null);
            if (customer == null)
                return "Customer not found.";
            policy.setCustomer(customer);
        } else {
            return "Customer ID is required.";
        }
        if (vehicleId != null) {
            Vehicle vehicle = vehicleRepo.findById(UUID.fromString(vehicleId)).orElse(null);
            if (vehicle == null)
                return "Vehicle not found.";
            policy.setVehicle(vehicle);
        } else {
            return "Vehicle ID is required.";
        }
        policyRepo.save(policy);
        return "Policy saved successfully.";
    }

 
    public Page<Policy> getAllPoliciesSortedAndPaged(int page, int size, String sortField, String direction) {
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc")
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;
        Sort sort = Sort.by(sortDirection, sortField);
        PageRequest pageable = PageRequest.of(page, size, sort);
        return policyRepo.findAll(pageable);
    }

  
    public Page<Policy> getPoliciesByCustomer(String customerId, int page, int size, String sortField,
            String direction) {
        Customer customer = customerRepo.findById(UUID.fromString(customerId)).orElse(null);
        if (customer == null)
            return Page.empty();
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        PageRequest pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortField));
        return policyRepo.findByCustomer(customer, pageable);
    }

   
    public List<Policy> getAllPolicies() {
        return policyRepo.findAll();
    }
}
