package _5.IkazeDivin.VehicleInsuranceManagementSystem.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Claim;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Policy;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.ClaimRepository;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.PolicyRepository;

@Service
public class ClaimService {

    @Autowired
    private ClaimRepository claimRepo;

    @Autowired
    private PolicyRepository policyRepo;


    public String saveClaim(Claim claim, String policyId) {
        
        if (claimRepo.existsByClaimNumber(claim.getClaimNumber())) {
            return "A claim with this claim number already exists.";
        }
        if (policyId != null) {
            Policy policy = policyRepo.findById(UUID.fromString(policyId)).orElse(null);
            if (policy == null)
                return "Policy not found. Please provide a valid policy_id.";
            claim.setPolicy(policy);
        } else {
            return "Policy ID is required.";
        }
        
        if (claim.getClaimStatus() == null) {
            claim.setClaimStatus(_5.IkazeDivin.VehicleInsuranceManagementSystem.domain.EClaimStatus.PENDING);
        }
        claimRepo.save(claim);
        return "Claim filed successfully.";
    }

    
    public List<Claim> getClaimsByPolicy(String policyId) {
        List<Claim> claims = claimRepo.findByPolicyId(UUID.fromString(policyId));
        return claims.isEmpty() ? null : claims;
    }

  
    public List<Claim> getAllClaims() {
        return claimRepo.findAll();
    }
}
