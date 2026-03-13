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

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Vehicle;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping(value = "/save", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveVehicle(@RequestBody Vehicle vehicle,
            @RequestParam String customerId) {
        String response = vehicleService.saveVehicle(vehicle, customerId);
        if (response.equals("Vehicle registered successfully.")) {
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/byCustomer", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getVehiclesByCustomer(@RequestParam String customerId) {
        var vehicles = vehicleService.getVehiclesByCustomer(customerId);
        if (vehicles != null) {
            return new ResponseEntity<>(vehicles, HttpStatus.OK);
        }
        return new ResponseEntity<>("No vehicles found for this customer.", HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAllVehicles() {
        return new ResponseEntity<>(vehicleService.getAllVehicles(), HttpStatus.OK);
    }
}
