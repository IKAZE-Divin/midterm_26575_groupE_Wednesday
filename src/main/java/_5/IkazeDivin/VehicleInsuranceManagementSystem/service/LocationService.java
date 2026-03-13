package _5.IkazeDivin.VehicleInsuranceManagementSystem.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.ELocationType;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Location;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.LocationRepository;


@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepo;


    public String saveChildLocation(Location location, String parentId) {
        if (parentId != null) {
            Location locationParent = locationRepo.findById(UUID.fromString(parentId)).orElse(null);
            if (locationParent == null) {
                return "Parent location not found.";
            } else {
                location.setParent(locationParent);
            }
        }
        if (!location.getType().equals(ELocationType.PROVINCE) && parentId == null) {
            return "Parent location is required for non-province locations.";
        }
        Boolean checkLocation = locationRepo.existsByCode(location.getCode());
        if (checkLocation) {
            return "Location with this code already exists.";
        }
        locationRepo.save(location);
        return "Location saved successfully.";
    }

    
    public Location resolveVillageById(UUID villageId) {
        return locationRepo.findById(villageId).orElse(null);
    }

    public List<Location> getAllLocations() {
        return locationRepo.findAll();
    }

    
    public Location findProvinceByCodeOrName(String codeOrName) {
        Location byCode = locationRepo.findByTypeAndCode(ELocationType.PROVINCE, codeOrName);
        if (byCode != null)
            return byCode;
        return locationRepo.findByTypeAndName(ELocationType.PROVINCE, codeOrName);
    }
}
