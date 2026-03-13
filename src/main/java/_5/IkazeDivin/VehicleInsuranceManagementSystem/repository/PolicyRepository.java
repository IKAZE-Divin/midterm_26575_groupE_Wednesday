package _5.IkazeDivin.VehicleInsuranceManagementSystem.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Customer;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.EInsuranceType;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Policy;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Vehicle;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, UUID> {

    
    Boolean existsByPolicyNumber(String policyNumber);

    
    Page<Policy> findAll(Pageable pageable);

    
    Page<Policy> findByCustomer(Customer customer, Pageable pageable);

    
    List<Policy> findByVehicle(Vehicle vehicle);

    
    Page<Policy> findByInsuranceType(EInsuranceType insuranceType, Pageable pageable);
}
