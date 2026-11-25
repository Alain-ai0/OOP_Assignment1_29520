package com.auca.taxobligation;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import com.auca.interfaces.*;
import com.auca.taxtype.TaxType;

import java.time.LocalDate;

public class TaxObligation implements Identifiable, Validatable{
    private String obligationId;
    private RegisteredTaxpayer taxpayer;
    private TaxType taxType;
    private LocalDate periodStart;
    private LocalDate periodEnd;
    private LocalDate dueDate;

    public TaxObligation() {}

    public TaxObligation(String obligationId, RegisteredTaxpayer taxpayer, TaxType taxType, LocalDate periodStart, LocalDate periodEnd, LocalDate dueDate) {
        this.obligationId = obligationId;
        this.taxpayer = taxpayer;
        this.taxType = taxType;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.dueDate = dueDate;
    }

    public String getObligationId() {
        return obligationId;
    }

    public void setObligationId(String obligationId) {
        this.obligationId = obligationId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public void setTaxpayer(RegisteredTaxpayer taxpayer) {
        this.taxpayer = taxpayer;
    }

    public TaxType getTaxType() {
        return taxType;
    }

    public void setTaxType(TaxType taxType) {
        this.taxType = taxType;
    }

    public LocalDate getPeriodStart() {
        return periodStart;
    }

    public void setPeriodStart(LocalDate periodStart) {
        this.periodStart = periodStart;
    }

    public LocalDate getPeriodEnd() {
        return periodEnd;
    }

    public void setPeriodEnd(LocalDate periodEnd) {
        this.periodEnd = periodEnd;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String getId() { return obligationId; }

    @Override
    public String getDisplayName() {
        return "Obligation " + obligationId + " (" + (taxType != null ? taxType.getTaxCode() : "N/A") + ")";
    }

    @Override
    public boolean isActive() { return taxpayer != null && taxpayer.isActive() && taxType != null && taxType.isActive(); }

    @Override
    public void validate() throws ValidationException {
        if (obligationId == null || obligationId.trim().isEmpty()) throw new ValidationException("Obligation ID required.");
        if (taxpayer == null || !taxpayer.isActive()) throw new ValidationException("Active registered taxpayer required.");
        if (taxType == null || !taxType.isActive()) throw new ValidationException("Active tax type required.");
        if (periodStart == null || periodEnd == null || dueDate == null ) throw new ValidationException("All dates required.");
        if (periodStart.isAfter(periodEnd) ) throw new ValidationException("Period start must be on or before period end.");
        if (dueDate.isBefore(periodEnd)) throw new ValidationException("Due date must not precede period end.");
    }

    @Override
    public String getSummary() {
        return "[" + obligationId + "] Taxpayer=" + (taxpayer != null ? taxpayer.getTin() : "N/A")
                + " | Type=" + (taxType != null ? taxType.getTaxCode() : "N/A") + " | Due=" + dueDate;
    }

    @Override
    public void printDetails() {
        System.out.println("Obligation ID: " + obligationId + " | Taxpayer: " + (taxpayer != null ? taxpayer.getDisplayName() : "N/A")
                + " | TaxType: " + (taxType != null ? taxType.getTaxCode() : "N/A")
                + " | Period: " + periodStart + " to " + periodEnd + " | Due: " + dueDate);
    }
}
