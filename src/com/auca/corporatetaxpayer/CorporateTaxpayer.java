package com.auca.corporatetaxpayer;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;

public class CorporateTaxpayer extends RegisteredTaxpayer{
    private String companyRegistrationNo;
    private String legalName;
    private LocalDate incorporationDate;
    private String businessSector;
    private String authorizedRepresentative;
    private BigDecimal annualTurnover;

    public CorporateTaxpayer() {
        super();
        this.companyRegistrationNo = "RC-0001";
        this.legalName = "E Corp Ltd";
        this.incorporationDate = LocalDate.now();
        this.businessSector = "Serives";
        this.authorizedRepresentative = "Director";
        this.annualTurnover = BigDecimal.ZERO;
    }

    public CorporateTaxpayer(String partyId, String firstName, String lastName, String email, String phoneNumber, LocalDate dateOfBirth, String tin, LocalDate registrationDate, String taxpayerStatus, String district, String sector, String taxOffice, String companyRegistrationNo, String legalName, LocalDate incorporationDate, String businessSector, String authorizedRepresentative, BigDecimal annualTurnover) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth, tin, registrationDate, taxpayerStatus, district, sector, taxOffice);
        this.companyRegistrationNo = companyRegistrationNo;
        this.legalName = legalName;
        this.incorporationDate = incorporationDate;
        this.businessSector = businessSector;
        this.authorizedRepresentative = authorizedRepresentative;
        this.annualTurnover = annualTurnover;
    }

    public String getCompanyRegistrationNo() {
        return companyRegistrationNo;
    }

    public void setCompanyRegistrationNo(String companyRegistrationNo) {
        this.companyRegistrationNo = companyRegistrationNo;
    }

    public String getLegalName() {
        return legalName;
    }

    public void setLegalName(String legalName) {
        this.legalName = legalName;
    }

    public LocalDate getIncorporationDate() {
        return incorporationDate;
    }

    public void setIncorporationDate(LocalDate incorporationDate) {
        this.incorporationDate = incorporationDate;
    }

    public String getBusinessSector() {
        return businessSector;
    }

    public void setBusinessSector(String businessSector) {
        this.businessSector = businessSector;
    }

    public String getAuthorizedRepresentative() {
        return authorizedRepresentative;
    }

    public void setAuthorizedRepresentative(String authorizedRepresentative) {
        this.authorizedRepresentative = authorizedRepresentative;
    }

    public BigDecimal getAnnualTurnover() {
        return annualTurnover;
    }

    public void setAnnualTurnover(BigDecimal annualTurnover) {
        this.annualTurnover = annualTurnover;
    }

    @Override
    public String getDisplayName() {
        return legalName + " [Corporate TIN: " + getTin() + "]";
    }

    @Override
    public void validate() throws ValidationException {
        super.validate();
        if (companyRegistrationNo == null || !companyRegistrationNo.trim().matches("[A-Z0-9-]{5,30}")) {
            throw new ValidationException("Company registration number must be 5 to 30 uppercase letters, digits, or hyphens. ");
        }
        if (legalName == null || legalName.trim().length() < 3 || legalName.trim().length() > 120) {
            throw new ValidationException("Legal name must be 3 to 120 characters.");
        }
        if (incorporationDate == null || (getRegistrationDate() != null && incorporationDate.isAfter(getRegistrationDate()))) {
            throw new ValidationException("Incorporation date must be before registration date. ");
        }
        if (annualTurnover == null || annualTurnover.compareTo(BigDecimal.ZERO) < 0
                || annualTurnover.scale() > 2 || annualTurnover.compareTo(new BigDecimal("999999999999.99")) > 0) {
            throw new ValidationException("Annual turnover must be 0 to 999999999999.99 with <=2 decimals.");
        }
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | RegNo: " + companyRegistrationNo + " | Turnover: " + annualTurnover;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Company Reg No: " + companyRegistrationNo + " | Legal Name: " + legalName
                + " | Inc Date: " + incorporationDate + " | Sector: " + businessSector
                + " | Rep: " + authorizedRepresentative + " | Turnover: " + annualTurnover);
    }
}
