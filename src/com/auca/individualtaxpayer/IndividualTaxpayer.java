package com.auca.individualtaxpayer;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class IndividualTaxpayer extends RegisteredTaxpayer{
    private String nationalId;
    private String occupation;
    private String businessName;
    private LocalDate businessStartDate;
    private BigDecimal annualTurnover;
    private Boolean resident;

    public IndividualTaxpayer() {
        super();
        this.nationalId = "1199000000000000";
        this.occupation = "Trader";
        this.businessName = "Sole Venture";
        this.businessStartDate = LocalDate.now();
        this.annualTurnover = BigDecimal.ZERO;
        this.resident = true;
    }

    public IndividualTaxpayer(String partyId, String firstName, String lastName, String email, String phoneNumber, LocalDate dateOfBirth, String tin, LocalDate registrationDate, String taxpayerStatus, String district, String sector, String taxOffice, String nationalId, String occupation, String businessName, LocalDate businessStartDate, BigDecimal annualTurnover, Boolean resident) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth, tin, registrationDate, taxpayerStatus, district, sector, taxOffice);
        this.nationalId = nationalId;
        this.occupation = occupation;
        this.businessName = businessName;
        this.businessStartDate = businessStartDate;
        this.annualTurnover = annualTurnover;
        this.resident = resident;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public LocalDate getBusinessStartDate() {
        return businessStartDate;
    }

    public void setBusinessStartDate(LocalDate businessStartDate) {
        this.businessStartDate = businessStartDate;
    }

    public BigDecimal getAnnualTurnover() {
        return annualTurnover;
    }

    public void setAnnualTurnover(BigDecimal annualTurnover) {
        this.annualTurnover = annualTurnover;
    }

    public Boolean getResident() {
        return resident;
    }

    public void setResident(Boolean resident) {
        this.resident = resident;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName().trim() + " [Individual TIN: " + getTin() + "]";
    }

    @Override
    public void validate() throws ValidationException {
        super.validate();
        if (nationalId == null || !nationalId.trim().matches("\\d{16}")) {
            throw new ValidationException("National ID must be exactly 16 digits. ");
        }
        if (occupation == null || occupation.trim().length() < 2 ) {
            throw new ValidationException("Occupation is required");
        }
        if (annualTurnover == null || annualTurnover.compareTo(BigDecimal.ZERO) < 0
                || annualTurnover.scale() > 2 || annualTurnover.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Annual turnover must be 0 to 999999999999.99 with <= 2 decimals.");
        }
        if (businessStartDate != null && getRegistrationDate() != null && businessStartDate.isAfter(getRegistrationDate())) {
            throw new ValidationException("Business start date must precede registration date.");
        }
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | National ID: " + nationalId + " | Turnover: " + annualTurnover;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("National ID: " + nationalId + " | Occupation: " + occupation
                + " | Business: " + businessName + " | Start: " + businessStartDate
                + " | Turnover: " + annualTurnover + " | Resident: " + resident);
    }
}
