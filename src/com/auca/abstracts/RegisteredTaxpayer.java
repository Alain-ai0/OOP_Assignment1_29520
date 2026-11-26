package com.auca.abstracts;

import com.auca.exceptions.ValidationException;
import java.time.LocalDate;

public abstract class RegisteredTaxpayer extends TaxParty{
    private String tin;
    private LocalDate registrationDate;
    private String taxpayerStatus;
    private String district;
    private String sector;
    private String taxOffice;

    protected RegisteredTaxpayer() {
        super();
        this.tin = "000000000";
        this.registrationDate = LocalDate.now();
        this.taxpayerStatus = "ACTIVE";
        this.district = "Gasabo";
        this.sector = "Kimironko";
        this.taxOffice = "Kigali Heights";
    }

    public RegisteredTaxpayer(String partyId, String firstName, String lastName, String email, String phoneNumber, LocalDate dateOfBirth, String tin, LocalDate registrationDate, String taxpayerStatus, String district, String sector, String taxOffice) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth);
        this.tin = tin;
        this.registrationDate = registrationDate;
        this.taxpayerStatus = taxpayerStatus;
        this.district = district;
        this.sector = sector;
        this.taxOffice = taxOffice;
    }

    public String getTin() {
        return tin;
    }

    public void setTin(String tin) {
        this.tin = tin;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getTaxpayerStatus() {
        return taxpayerStatus;
    }

    public void setTaxpayerStatus(String taxpayerStatus) {
        this.taxpayerStatus = taxpayerStatus;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getTaxOffice() {
        return taxOffice;
    }

    public void setTaxOffice(String taxOffice) {
        this.taxOffice = taxOffice;
    }

    @Override
    public void validate() throws ValidationException {
        super.validate();
        if (tin == null || !tin.trim().matches("\\d{9}")) {
            throw new ValidationException("TIN must be exactly 9 digits.");
        }
        if (registrationDate == null || registrationDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Registration date cannot be null or in the future");
        }
        if (getDateOfBirth() != null && registrationDate.isBefore(getDateOfBirth())) {
            throw new ValidationException("Date of Birth must be before registration date.");
        }
        if (!"ACTIVE".equalsIgnoreCase(taxpayerStatus) && !"INACTIVE".equalsIgnoreCase(taxpayerStatus)
                && !"SUSPENDED".equalsIgnoreCase(taxpayerStatus)) {
            throw new ValidationException("Taxpayer status must be ACTIVE, INACTIVE, or SUSPENDED.");
        }
        if (district == null || district.trim().length() < 2 || sector == null || sector.trim().length() < 2
                || taxOffice == null || taxOffice.trim().length() < 2) {
            throw new ValidationException("District, sector, and tax office are required.");
        }

    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | TIN: " + tin + " | Status: " + taxpayerStatus;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("TIN: " + tin + " | Reg Date: " + registrationDate + " | Status: " + taxpayerStatus
                + " | Location: " + district + "/" + sector + " | Office: " + taxOffice);
    }

}
