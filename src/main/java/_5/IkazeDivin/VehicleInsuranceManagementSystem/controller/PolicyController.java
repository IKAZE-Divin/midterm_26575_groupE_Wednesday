package _5.IkazeDivin.VehicleInsuranceManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Policy;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.service.PolicyService;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    @PostMapping(value = "/save", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> savePolicy(@RequestBody Policy policy,
            @RequestParam String customerId,
            @RequestParam String vehicleId) {
        String response = policyService.savePolicy(policy, customerId, vehicleId);
        if (response.equals("Policy saved successfully.")) {
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAllPolicies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "premiumAmount") String sortField,
            @RequestParam(defaultValue = "asc") String direction) {

        Page<Policy> policies = policyService.getAllPoliciesSortedAndPaged(page, size, sortField, direction);
        return new ResponseEntity<>(policies, HttpStatus.OK);
    }

    @GetMapping(value = "/byCustomer", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getPoliciesByCustomer(
            @RequestParam String customerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "startDate") String sortField,
            @RequestParam(defaultValue = "desc") String direction) {

        Page<Policy> policies = policyService.getPoliciesByCustomer(customerId, page, size, sortField, direction);
        if (policies.isEmpty()) {
            return new ResponseEntity<>("No policies found for this customer.", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(policies, HttpStatus.OK);
    }
}
