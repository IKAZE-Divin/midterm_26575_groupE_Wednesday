package _5.IkazeDivin.VehicleInsuranceManagementSystem.domain;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * Claim represents an insurance claim filed against a policy.
 *
 * Relationships:
 * - Many-to-One with Policy (One-to-Many from Policy side):
 * A single policy can have many claims. The foreign key `policy_id` lives in
 * the claims table.
 * - One-to-One with ClaimInvestigator (inverse side):
 * Each claim is assigned exactly one investigator.
 * The join column (claim_id) is defined on the ClaimInvestigator side.
 */
@Entity
@Table(name = "claims")
public class Claim {

    @Id
    @Column(name = "claim_id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "claim_number", unique = true)
    private String claimNumber;

    @Column(name = "description")
    private String description;

    @Column(name = "claim_amount")
    private double claimAmount;

    @Column(name = "claim_date")
    private LocalDate claimDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "claim_status")
    private EClaimStatus claimStatus;

    @ManyToOne
    @JoinColumn(name = "policy_id", referencedColumnName = "policy_id")
    private Policy policy;

    @OneToOne(mappedBy = "claim")
    private ClaimInvestigator investigator;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getClaimNumber() {
        return claimNumber;
    }

    public void setClaimNumber(String claimNumber) {
        this.claimNumber = claimNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getClaimAmount() {
        return claimAmount;
    }

    public void setClaimAmount(double claimAmount) {
        this.claimAmount = claimAmount;
    }

    public LocalDate getClaimDate() {
        return claimDate;
    }

    public void setClaimDate(LocalDate claimDate) {
        this.claimDate = claimDate;
    }

    public EClaimStatus getClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(EClaimStatus claimStatus) {
        this.claimStatus = claimStatus;
    }

    public Policy getPolicy() {
        return policy;
    }

    public void setPolicy(Policy policy) {
        this.policy = policy;
    }

    public ClaimInvestigator getInvestigator() {
        return investigator;
    }

    public void setInvestigator(ClaimInvestigator investigator) {
        this.investigator = investigator;
    }
}
