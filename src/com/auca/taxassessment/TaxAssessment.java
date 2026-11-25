package com.auca.taxassessment;
import com.auca.exceptions.ValidationException;
import com.auca.interfaces.*;
import com.auca.taxdeclaration.TaxDeclaration;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxAssessment implements Identifiable, Validatable{
    private String assessmentId;
    private TaxDeclaration declaration;
    private BigDecimal assessedTax;
    private BigDecimal adjustmentAmount;
    private LocalDate assessmentDate;
    private String status;

    public TaxAssessment() {}

    public TaxAssessment(String assessmentId, TaxDeclaration declaration, BigDecimal assessedTax, BigDecimal adjustmentAmount, LocalDate assessmentDate, String status) {
        this.assessmentId = assessmentId;
        this.declaration = declaration;
        this.assessedTax = assessedTax;
        this.adjustmentAmount = adjustmentAmount;
        this.assessmentDate = assessmentDate;
        this.status = status;
    }

    public BigDecimal getTotalAmount() {
        BigDecimal base = assessedTax == null ? BigDecimal.ZERO : assessedTax;
        BigDecimal adj = adjustmentAmount == null ? BigDecimal.ZERO : adjustmentAmount;
        return base.add(adj);
    }

    public String getAssessmentId() {
        return assessmentId;
    }

    public void setAssessmentId(String assessmentId) {
        this.assessmentId = assessmentId;
    }

    public TaxDeclaration getDeclaration() {
        return declaration;
    }

    public void setDeclaration(TaxDeclaration declaration) {
        this.declaration = declaration;
    }

    public BigDecimal getAssessedTax() {
        return assessedTax;
    }

    public void setAssessedTax(BigDecimal assessedTax) {
        this.assessedTax = assessedTax;
    }

    public BigDecimal getAdjustmentAmount() {
        return adjustmentAmount;
    }

    public void setAdjustmentAmount(BigDecimal adjustmentAmount) {
        this.adjustmentAmount = adjustmentAmount;
    }

    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }

    public void setAssessmentDate(LocalDate assessmentDate) {
        this.assessmentDate = assessmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String getId() { return assessmentId; }

    @Override
    public String getDisplayName() { return "Assessment " + assessmentId + " [" + status + "]"; }

    @Override
    public boolean isActive() {return "CONFIRMED".equalsIgnoreCase(status); }

    @Override
    public void validate() throws ValidationException {
        if (assessmentId == null || assessmentId.trim().isEmpty()) throw new ValidationException("Assessment ID required. ");
        if (declaration == null) throw new ValidationException("Declaration required");
        if ("REJECTED".equalsIgnoreCase(declaration.getStatus())) {
            throw new ValidationException("Rejected declaration cannot be assessed.");
        }
        if (assessedTax == null || assessedTax.compareTo(BigDecimal.ZERO) < 0 || assessedTax.scale() > 2) {
            throw new ValidationException("Assessed tax must be greter or equal to 0 with less than or equal to two decimals.");
        }
        if (adjustmentAmount == null || adjustmentAmount.scale() > 2) {
            throw new ValidationException("Adjustment amount must have less than or equal to two decimals.");
        }
        if (getTotalAmount().compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException("Assessment total cannot be negative. ");
        }
        if (assessmentDate == null || assessmentDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Invalid assessment date.");
        }
        if (!"DRAFT".equalsIgnoreCase(status) && !"CONFIRMED".equalsIgnoreCase(status) && !"CANCELLED".equalsIgnoreCase(status)) {
            throw new ValidationException("Assessment status must be DRAFT, CONFIRMED or CANCELLED. ");
        }
    }

    @Override
    public String getSummary() {
        return "[" + assessmentId + "] Total=" + getTotalAmount() + " | Status=" + status;
    }

    @Override
    public void printDetails() {
        System.out.println("Assessment ID: " + assessmentId + " | Declaration=" + (declaration != null ? declaration.getId() : "N/A")
                + " | Assessed: " + assessedTax + " | Adj: " + adjustmentAmount + " | Total: " + getTotalAmount()
                + " | Date: " + assessmentDate + " | Status: " + status);
    }
}
