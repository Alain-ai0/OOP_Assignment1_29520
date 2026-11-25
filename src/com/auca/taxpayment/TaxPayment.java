package com.auca.taxpayment;
import com.auca.interfaces.*;
import com.auca.taxassessment.TaxAssessment;

import com.auca.exceptions.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;

public class TaxPayment implements Identifiable, Validatable {
    private String paymentId;
    private TaxAssessment assessment;
    private String paymentReference;
    private BigDecimal amount;
    private LocalDate paymentDate;
    private String paymentMethod;

    public TaxPayment() {}

    public TaxPayment(String paymentId, TaxAssessment assessment, String paymentReference, BigDecimal amount, LocalDate paymentDate, String paymentMethod) {
        this.paymentId = paymentId;
        this.assessment = assessment;
        this.paymentReference = paymentReference;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public TaxAssessment getAssessment() {
        return assessment;
    }

    public void setAssessment(TaxAssessment assessment) {
        this.assessment = assessment;
    }

    public String getPaymentReference() {
        return paymentReference;
    }

    public void setPaymentReference(String paymentReference) {
        this.paymentReference = paymentReference;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String getId() { return paymentId; }

    @Override
    public String getDisplayName() { return "Payment " + paymentId + " (" + amount + ")"; }

    @Override
    public boolean isActive() { return assessment != null && "CONFIRMED".equalsIgnoreCase(assessment.getStatus()); }

    @Override
    public void validate() throws ValidationException {
        if (paymentId == null || paymentId.trim().isEmpty()) throw new ValidationException("Payment ID required.");
        if (assessment == null || !"CONFIRMED".equalsIgnoreCase(assessment.getStatus())) {
            throw new ValidationException("Payment requires a CONFIRMED assessment.");
        }
        if (paymentReference == null || paymentReference.trim().isEmpty()) {
            throw new ValidationException("Payment reference required.");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0 || amount.scale() > 2) {
            throw new ValidationException("Payment amount must be > 0 with <= 2 decimals.");
        }
        if (paymentDate == null || paymentDate.isAfter(LocalDate.now())) {
            throw new ValidationException("Invalid payment date.");
        }
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new ValidationException("Payment method required.");
        }
    }

    @Override
    public String getSummary() {
        return "[" + paymentId + "] Ref=" + paymentReference + " | Amt=" + amount + " | Date=" + paymentDate;
    }

    @Override
    public void printDetails() {
        System.out.println("Payment ID: " + paymentId + " | Assessment: " + (assessment != null ? assessment.getId() : "N/A")
                + " | Ref: " + paymentReference + " | Amount: " + amount + " | Date: " + paymentDate + " | Method: " + paymentMethod);
    }
}
