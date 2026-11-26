package com.auca.revenueofficer;
import com.auca.abstracts.TaxParty;
import com.auca.exceptions.ValidationException;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RevenueOfficer extends TaxParty{
    private String staffNumber;
    private String department;
    private String role;
    private LocalDate hireDate;
    private BigDecimal approvalLimit;
    private Boolean active;

    public RevenueOfficer() {
        super();
        this.staffNumber = "STF-001";
        this.department = "Compliance";
        this.role = "Auditor";
        this.hireDate = LocalDate.now();
        this.approvalLimit = BigDecimal.ZERO;
        this.active = true;
    }

    public RevenueOfficer(String partyId, String firstName, String lastName, String email, String phoneNumber, LocalDate dateOfBirth, String staffNumber, String department, String role, LocalDate hireDate, BigDecimal approvalLimit, Boolean active) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth);
        this.staffNumber = staffNumber;
        this.department = department;
        this.role = role;
        this.hireDate = hireDate;
        this.approvalLimit = approvalLimit;
        this.active = active;
    }

    public String getStaffNumber() {
        return staffNumber;
    }

    public void setStaffNumber(String staffNumber) {
        this.staffNumber = staffNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public BigDecimal getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(BigDecimal approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    @Override
    public boolean isActive() { return active; }

    @Override
    public String getDisplayName() {
        return super.getDisplayName().trim() + " [Office #" + staffNumber + "]";
    }

    @Override
    public void validate() throws ValidationException {
        super.validate();
        if (staffNumber == null || staffNumber.trim().length() < 3) {
            throw new ValidationException("Staff number is required. ");
        }
        if (hireDate == null || hireDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Hire date cannot be null or in the future. ");
        }
        if (approvalLimit == null || approvalLimit.compareTo(BigDecimal.ZERO) < 0 || approvalLimit.scale() > 2) {
            throw new ValidationException("Approval limit must be >= 0 with <= 2 decimals.");
        }
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | Staff No: " + staffNumber + " | Limit: " + approvalLimit + " | Active: " + active;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Staff No: " + staffNumber + " | Dept: " + department + " | Role: " + role
                + " | Hired: " + hireDate + " | Limit: " + approvalLimit + " | Active: " + active);
    }
}
