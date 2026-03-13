package _5.IkazeDivin.VehicleInsuranceManagementSystem.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Claim;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.ClaimInvestigator;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.ClaimInvestigatorRepository;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.ClaimRepository;


@Service
public class ClaimInvestigatorService {

    @Autowired
    private ClaimInvestigatorRepository investigatorRepo;

    @Autowired
    private ClaimRepository claimRepo;

    public String saveInvestigator(ClaimInvestigator investigator, String claimId) {
     
        if (investigatorRepo.existsByInvestigatorCode(investigator.getInvestigatorCode())) {
            return "An investigator with this code already exists.";
        }
        if (claimId != null) {
            Claim claim = claimRepo.findById(UUID.fromString(claimId)).orElse(null);
            if (claim == null)
                return "Claim not found. Please provide a valid claim_id.";
            
            ClaimInvestigator existing = investigatorRepo.findByClaimId(UUID.fromString(claimId));
            if (existing != null) {
                return "This claim already has an investigator assigned.";
            }
            investigator.setClaim(claim);
        } else {
            return "Claim ID is required.";
        }
        investigatorRepo.save(investigator);
        return "Investigator assigned to claim successfully.";
    }


    public ClaimInvestigator getInvestigatorByClaim(String claimId) {
        return investigatorRepo.findByClaimId(UUID.fromString(claimId));
    }
}
