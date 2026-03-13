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

import _5.IkazeDivin.VehicleInsuranceManagementSystem.domain.ClaimInvestigator;
import _5.IkazeDivin.VehicleInsuranceManagementSystem.service.ClaimInvestigatorService;

@RestController
@RequestMapping("/api/investigators")
public class ClaimInvestigatorController {

    @Autowired
    private ClaimInvestigatorService investigatorService;

    @PostMapping(value = "/save", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> saveInvestigator(@RequestBody ClaimInvestigator investigator,
            @RequestParam String claimId) {
        String response = investigatorService.saveInvestigator(investigator, claimId);
        if (response.equals("Investigator assigned to claim successfully.")) {
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        }
    }

    @GetMapping(value = "/byClaim", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getInvestigatorByClaim(@RequestParam String claimId) {
        ClaimInvestigator investigator = investigatorService.getInvestigatorByClaim(claimId);
        if (investigator != null) {
            return new ResponseEntity<>(investigator, HttpStatus.OK);
        }
        return new ResponseEntity<>("No investigator found for this claim.", HttpStatus.NOT_FOUND);
    }
}
