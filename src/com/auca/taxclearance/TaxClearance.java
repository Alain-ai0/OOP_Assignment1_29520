package com.auca.taxclearance;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import com.auca.interfaces.*;
import com.auca.revenueofficer.RevenueOfficer;

import java.time.LocalDate;

public class TaxClearance implements Identifiable, Validatable {
    private String clearanceId;
    private RegisteredTaxpayer taxpayer;
    private LocalDate requestDate;
    private LocalDate expiryDate;
    private String status;
    private RevenueOfficer approvedBy;

    public TaxClearance() {
    }

    public TaxClearance(String clearanceId, RegisteredTaxpayer taxpayer, LocalDate requestDate, LocalDate expiryDate, String status, RevenueOfficer approvedBy) {
        this.clearanceId = clearanceId;
        this.taxpayer = taxpayer;
        this.requestDate = requestDate;
        this.expiryDate = expiryDate;
        this.status = status;
        this.approvedBy = approvedBy;
    }

    public String getClearanceId() {
        return clearanceId;
    }

    public void setClearanceId(String clearanceId) {
        this.clearanceId = clearanceId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public void setTaxpayer(RegisteredTaxpayer taxpayer) {
        this.taxpayer = taxpayer;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public RevenueOfficer getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(RevenueOfficer approvedBy) {
        this.approvedBy = approvedBy;
    }

    @Override
    public String getId() {
        return clearanceId;
    }

    @Override
    public String getDisplayName() {
        return "Clearance " + clearanceId + " [" + status + "]";
    }

    @Override
    public boolean isActive() {
        return "APPROVED".equalsIgnoreCase(status) && expiryDate != null && !expiryDate.isBefore(LocalDate.now());
    }

    @Override
    public void validate() throws ValidationException {
        if (clearanceId == null || clearanceId.trim().isEmpty())
            throw new ValidationException("Clearance ID required.");
        if (taxpayer == null) throw new ValidationException("Taxpayer required.");
        if (requestDate == null || expiryDate == null)
            throw new ValidationException("Request and expiry dates required.");
        if (!expiryDate.isAfter(requestDate)) throw new ValidationException("Expiry date must be after request date.");
        if (!"PENDING".equalsIgnoreCase(status) && !"APPROVED".equalsIgnoreCase(status) && !"REJECTED".equalsIgnoreCase(status)) {
            throw new ValidationException("Clearance status must be PENDING, APPROVED, or REJECTED.");
        }
        if ("APPROVED".equalsIgnoreCase(status)) {
            if (!taxpayer.isActive()) throw new ValidationException("Taxpayer must be active for APPROVED clearance.");
            if (approvedBy == null || !approvedBy.isActive()) {
                throw new ValidationException("Active approving revenue officer required for APPROVED clearance.");
            }
        }
    }

    @Override
    public String getSummary() {
        return "[" + clearanceId + "] TIN=" + (taxpayer != null ? taxpayer.getTin() : "N/A")
                + " | Status=" + status + " | Exp=" + expiryDate;
    }

    @Override
    public void printDetails() {
        System.out.println("Clearance ID: " + clearanceId + " | Taxpayer: " + (taxpayer != null ? taxpayer.getDisplayName() : "N/A")
                + " | Req: " + requestDate + " | Exp: " + expiryDate + " | Status: " + status
                + " | Officer: " + (approvedBy != null ? approvedBy.getDisplayName() : "None"));
    }
}