package _5.IkazeDivin.VehicleInsuranceManagementSystem.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Customer;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Vehicle;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.CustomerRepository;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.VehicleRepository;


@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepo;

    @Autowired
    private CustomerRepository customerRepo;


    public String saveVehicle(Vehicle vehicle, String customerId) {
       
        if (vehicleRepo.existsByVin(vehicle.getVin())) {
            return "A vehicle with this VIN already exists.";
        }
        
        if (vehicleRepo.existsByLicensePlate(vehicle.getLicensePlate())) {
            return "A vehicle with this license plate already exists.";
        }
        
        if (customerId != null) {
            Customer customer = customerRepo.findById(UUID.fromString(customerId)).orElse(null);
            if (customer == null) {
                return "Customer not found. Please provide a valid customer_id.";
            }
            vehicle.setCustomer(customer);
        } else {
            return "Customer ID is required.";
        }
        vehicleRepo.save(vehicle);
        return "Vehicle registered successfully.";
    }

   
    public List<Vehicle> getVehiclesByCustomer(String customerId) {
        List<Vehicle> vehicles = vehicleRepo.findByCustomerId(UUID.fromString(customerId));
        if (!vehicles.isEmpty()) {
            return vehicles;
        }
        return null;
    }

    
    public List<Vehicle> getAllVehicles() {
        return vehicleRepo.findAll();
    }
}
