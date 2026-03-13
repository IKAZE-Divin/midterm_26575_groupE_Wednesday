package _5.IkazeDivin.VehicleInsuranceManagementSystem.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Claim;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.EClaimStatus;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Policy;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, UUID> {

    Boolean existsByClaimNumber(String claimNumber);

    List<Claim> findByPolicy(Policy policy);

    List<Claim> findByClaimStatus(EClaimStatus claimStatus);

    List<Claim> findByPolicyId(UUID policyId);
}
