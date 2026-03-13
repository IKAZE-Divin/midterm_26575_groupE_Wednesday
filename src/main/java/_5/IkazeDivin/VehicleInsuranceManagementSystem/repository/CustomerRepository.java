package _5.IkazeDivin.VehicleInsuranceManagementSystem.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

        Boolean existsByEmail(String email);

        Boolean existsByPhoneNumber(String phoneNumber);

        Boolean existsByNationalId(String nationalId);

        @Query("SELECT c FROM Customer c " +
                        "WHERE c.village.parent.parent.parent.parent.code = :provinceCode " +
                        "OR c.village.parent.parent.parent.parent.name = :provinceName")
        List<Customer> findCustomersByProvinceCodeOrName(
                        @Param("provinceCode") String provinceCode,
                        @Param("provinceName") String provinceName);

        List<Customer> findByVillageId(UUID villageId);
}
