package _5.IkazeDivin.VehicleInsuranceManagementSystem.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Customer;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Vehicle;


@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {

  
    Boolean existsByVin(String vin);

   
    Boolean existsByLicensePlate(String licensePlate);

    List<Vehicle> findByCustomer(Customer customer);

    List<Vehicle> findByCustomerId(UUID customerId);
}
