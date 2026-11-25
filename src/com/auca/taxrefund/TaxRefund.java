package com.auca.taxrefund;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import com.auca.interfaces.*;
import com.auca.taxassessment.TaxAssessment;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxRefund implements Identifiable, Validatable{
    private String refundId;
    private RegisteredTaxpayer taxpayer;
    private TaxAssessment assessment;
    private BigDecimal requestedAmount;
    private LocalDate requestDate;
    private String status;

    public TaxRefund() {}

    public TaxRefund(String refundId, RegisteredTaxpayer taxpayer, TaxAssessment assessment, BigDecimal requestedAmount, LocalDate requestDate, String status) {
        this.refundId = refundId;
        this.taxpayer = taxpayer;
        this.assessment = assessment;
        this.requestedAmount = requestedAmount;
        this.requestDate = requestDate;
        this.status = status;
    }

    public String getRefundId() {
        return refundId;
    }

    public void setRefundId(String refundId) {
        this.refundId = refundId;
    }

    public RegisteredTaxpayer getTaxpayer() {
        return taxpayer;
    }

    public void setTaxpayer(RegisteredTaxpayer taxpayer) {
        this.taxpayer = taxpayer;
    }

    public TaxAssessment getAssessment() {
        return assessment;
    }

    public void setAssessment(TaxAssessment assessment) {
        this.assessment = assessment;
    }

    public BigDecimal getRequestedAmount() {
        return requestedAmount;
    }

    public void setRequestedAmount(BigDecimal requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String getId() { return refundId; }

    @Override
    public String getDisplayName() { return "Refund " + refundId + " [" + status + "]"; }

    @Override
    public boolean isActive() { return "PENDING".equalsIgnoreCase(status); }

    @Override
    public void validate() throws ValidationException {
        if (refundId == null || refundId.trim().isEmpty()) throw new ValidationException("Refund ID required.");
        if (taxpayer == null) throw new ValidationException("Taxpayer required.");
        if (assessment == null) throw new ValidationException("Assessment required.");
        if (requestedAmount == null || requestedAmount.compareTo(BigDecimal.ZERO) <= 0 || requestedAmount.scale() > 2) {
            throw new ValidationException("Requested amount must be > 0 with <= 2 decimals.");
        }
        if (requestDate == null || requestDate.isAfter(LocalDate.now())) throw new ValidationException("Invalid request date.");
        if (!"PENDING".equalsIgnoreCase(status) && !"APPROVED".equalsIgnoreCase(status) && !"REJECTED".equalsIgnoreCase(status)) {
            throw new ValidationException("Refund status must be PENDING, APPROVED, or REJECTED.");
        }
    }

    @Override
    public String getSummary() {
        return "[" + refundId + "] Amt=" + requestedAmount + " | Status=" + status;
    }

    @Override
    public void printDetails() {
        System.out.println("Refund ID: " + refundId + " | Taxpayer: " + (taxpayer != null ? taxpayer.getTin() : "N/A")
                + " | Assessment: " + (assessment != null ? assessment.getId() : "N/A")
                + " | Amount: " + requestedAmount + " | Date: " + requestDate + " | Status: " + status);
    }
}
