package _5.IkazeDivin.VehicleInsuranceManagementSystem.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.ClaimInvestigator;

@Repository
public interface ClaimInvestigatorRepository extends JpaRepository<ClaimInvestigator, UUID> {

    Boolean existsByInvestigatorCode(String investigatorCode);

    ClaimInvestigator findByClaimId(UUID claimId);
}
