package _5.IkazeDivin.VehicleInsuranceManagementSystem.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.ELocationType;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Location;

@Repository
public interface LocationRepository extends JpaRepository<Location, UUID> {

        Boolean existsByCode(String code);

        Location findByTypeAndCode(ELocationType type, String code);

        Location findByTypeAndName(ELocationType type, String name);

        List<Location> findByTypeAndParent(ELocationType type, Location parent);

        @Query("SELECT l FROM Location l WHERE l.type = 'VILLAGE' " +
                        "AND l.parent.parent.parent.parent.code = :provinceCode " +
                        "OR l.type = 'VILLAGE' AND l.parent.parent.parent.parent.name = :provinceName")
        List<Location> findAllVillagesByProvinceCodeOrName(
                        @Param("provinceCode") String provinceCode,
                        @Param("provinceName") String provinceName);
}
