package com.auca.taxdeclaration;
import com.auca.exceptions.ValidationException;
import com.auca.interfaces.*;
import com.auca.taxobligation.TaxObligation;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxDeclaration implements Identifiable, Validatable{
    private String declarationId;
    private TaxObligation obligation;
    private LocalDate filingDate;
    private BigDecimal taxableAmount;
    private BigDecimal declaredTax;
    private String status;

    public TaxDeclaration() {}

    public TaxDeclaration(String declarationId, TaxObligation obligation, LocalDate filingDate, BigDecimal taxableAmount, BigDecimal declaredTax, String status) {
        this.declarationId = declarationId;
        this.obligation = obligation;
        this.filingDate = filingDate;
        this.taxableAmount = taxableAmount;
        this.declaredTax = declaredTax;
        this.status = status;
    }

    public String getDeclarationId() {
        return declarationId;
    }

    public void setDeclarationId(String declarationId) {
        this.declarationId = declarationId;
    }

    public TaxObligation getObligation() {
        return obligation;
    }

    public void setObligation(TaxObligation obligation) {
        this.obligation = obligation;
    }

    public LocalDate getFilingDate() {
        return filingDate;
    }

    public void setFilingDate(LocalDate filingDate) {
        this.filingDate = filingDate;
    }

    public BigDecimal getTaxableAmount() {
        return taxableAmount;
    }

    public void setTaxableAmount(BigDecimal taxableAmount) {
        this.taxableAmount = taxableAmount;
    }

    public BigDecimal getDeclaredTax() {
        return declaredTax;
    }

    public void setDeclaredTax(BigDecimal declaredTax) {
        this.declaredTax = declaredTax;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String getId() { return declarationId; }

    @Override
    public String getDisplayName() { return "Declaration " + declarationId + " [" + status + "]"; }

    @Override
    public boolean isActive() { return !"REJECTED".equalsIgnoreCase(status); }

    @Override
    public void validate() throws ValidationException {
        if (declarationId == null || declarationId.trim().isEmpty()) throw new ValidationException(" Declaration ID required.");
        if (obligation == null) throw new ValidationException("Obligation required.");
        if (filingDate == null || filingDate.isAfter(LocalDate.now())) throw new ValidationException(" Invalid filing date.");
        if (taxableAmount == null || taxableAmount.compareTo(BigDecimal.ZERO) < 0 || taxableAmount.scale() > 2) {
            throw new ValidationException("Invalid taxable amount.");
        }
        if (declaredTax == null || declaredTax.compareTo(BigDecimal.ZERO) < 0 || declaredTax.scale() > 2) {
            throw new ValidationException("Invalid taxable amount.");
        }
        if (status == null || status.trim().isEmpty()) throw new ValidationException("Status required.");
    }

    @Override
    public String getSummary() {
        return "[" + declarationId + "] Tax=" + declaredTax + " | Status=" + status + " | Filed=" + filingDate;
    }

    @Override
    public void printDetails() {
        System.out.println("Declaration ID: " + declarationId + " | Obligation: " + (obligation != null ? obligation.getId() : "N/A")
                + " | Filed: " + filingDate + " | Taxable: " + taxableAmount + " | Declared: " + declaredTax + " | Status: " + status);
    }
}
