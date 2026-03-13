package _5.IkazeDivin.VehicleInsuranceManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Location;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.service.LocationService;

@RestController
@RequestMapping("/api/locations")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @PostMapping(value = "/save", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveLocation(@RequestBody Location location,
            @RequestParam(required = false) String parentId) {
        String response = locationService.saveChildLocation(location, parentId);
        if (response.equals("Location saved successfully.")) {
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAllLocations() {
        return new ResponseEntity<>(locationService.getAllLocations(), HttpStatus.OK);
    }


    @GetMapping(value = "/province", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getProvince(@RequestParam String codeOrName) {
        Location province = locationService.findProvinceByCodeOrName(codeOrName);
        if (province != null) {
            return new ResponseEntity<>(province, HttpStatus.OK);
        }
        return new ResponseEntity<>("Province not found.", HttpStatus.NOT_FOUND);
    }
}
