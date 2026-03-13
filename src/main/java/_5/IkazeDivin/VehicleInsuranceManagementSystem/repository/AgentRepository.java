package _5.IkazeDivin.VehicleInsuranceManagementSystem.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Agent;

/**
 * AgentRepository provides data access for Agent entities.
 *
 * existsByEmployeeCode: existsBy() implementation to check existence before
 * saving,
 * preventing duplicate agent registrations.
 */
@Repository
public interface AgentRepository extends JpaRepository<Agent, UUID> {

    /**
     * existsBy(): Prevent duplicate agents by checking employee code uniqueness.
     * Spring Data JPA generates: SELECT COUNT(*) > 0 FROM agents WHERE
     * employee_code = ?
     */
    Boolean existsByEmployeeCode(String employeeCode);

    /**
     * existsBy(): Check by email.
     */
    Boolean existsByEmail(String email);
}
