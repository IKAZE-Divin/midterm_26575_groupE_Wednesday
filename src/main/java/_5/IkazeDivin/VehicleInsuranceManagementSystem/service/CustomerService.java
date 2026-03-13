package _5.IkazeDivin.VehicleInsuranceManagementSystem.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Customer;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.Location;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.CustomerRepository;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.repository.LocationRepository;


@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepo;

    @Autowired
    private LocationRepository locationRepo;

    
    public String saveCustomer(Customer customer, String villageId) {
        
        if (customerRepo.existsByEmail(customer.getEmail())) {
            return "A customer with this email already exists.";
        }
        
        if (customerRepo.existsByPhoneNumber(customer.getPhoneNumber())) {
            return "A customer with this phone number already exists.";
        }
        
        if (customerRepo.existsByNationalId(customer.getNationalId())) {
            return "A customer with this national ID already exists.";
        }
       
        if (villageId != null) {
            Location village = locationRepo.findById(UUID.fromString(villageId)).orElse(null);
            if (village == null) {
                return "Village not found. Please provide a valid village_id.";
            }
            customer.setVillage(village);
        } else {
            return "Village ID is required.";
        }
        customerRepo.save(customer);
        return "Customer saved successfully.";
    }

  
    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

   
    public List<Customer> getCustomersByProvince(String provinceCode, String provinceName) {
        List<Customer> customers = customerRepo.findCustomersByProvinceCodeOrName(provinceCode, provinceName);
        if (customers != null && !customers.isEmpty()) {
            return customers;
        }
        return null;
    }

    
    public Customer getCustomerById(String id) {
        return customerRepo.findById(UUID.fromString(id)).orElse(null);
    }
}
