package com.auca.penalty;
import com.auca.interfaces.*;
import com.auca.taxobligation.TaxObligation;
import com.auca.exceptions.ValidationException;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Penalty implements Identifiable, Validatable{
    private String penaltyId;
    private TaxObligation obligation;
    private String penaltyType;
    private BigDecimal baseAmount;
    private BigDecimal penaltyRate;
    private BigDecimal penaltyAmount;

    public Penalty() {}

    public Penalty(String penaltyId, TaxObligation obligation, String penaltyType, BigDecimal baseAmount, BigDecimal penaltyRate, BigDecimal penaltyAmount) {
        this.penaltyId = penaltyId;
        this.obligation = obligation;
        this.penaltyType = penaltyType;
        this.baseAmount = baseAmount;
        this.penaltyRate = penaltyRate;
        this.penaltyAmount = penaltyAmount;
    }

    public static BigDecimal calculatePenalty(BigDecimal base, BigDecimal rate) {
        return base.multiply(rate).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    public String getPenaltyId() {
        return penaltyId;
    }

    public void setPenaltyId(String penaltyId) {
        this.penaltyId = penaltyId;
    }

    public TaxObligation getObligation() {
        return obligation;
    }

    public void setObligation(TaxObligation obligation) {
        this.obligation = obligation;
    }

    public String getPenaltyType() {
        return penaltyType;
    }

    public void setPenaltyType(String penaltyType) {
        this.penaltyType = penaltyType;
    }

    public BigDecimal getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(BigDecimal baseAmount) {
        this.baseAmount = baseAmount;
    }

    public BigDecimal getPenaltyRate() {
        return penaltyRate;
    }

    public void setPenaltyRate(BigDecimal penaltyRate) {
        this.penaltyRate = penaltyRate;
    }

    public BigDecimal getPenaltyAmount() {
        return penaltyAmount;
    }

    public void setPenaltyAmount(BigDecimal penaltyAmount) {
        this.penaltyAmount = penaltyAmount;
    }

    @Override
    public String getId() { return penaltyId; }

    @Override
    public String getDisplayName() { return "Penalty " + penaltyId + " (" + penaltyType + ": " + penaltyAmount + ")"; }

    @Override
    public boolean isActive() { return penaltyAmount != null && penaltyAmount.compareTo(BigDecimal.ZERO) > 0; }

    @Override
    public void validate() throws ValidationException {
        if (penaltyId == null || penaltyId.trim().isEmpty()) throw new ValidationException("Penalty ID required.");
        if (obligation == null) throw new ValidationException("Obligation required.");
        if (penaltyType == null || penaltyType.trim().isEmpty()) throw new ValidationException("Penalty type required.");
        if (baseAmount == null || baseAmount.compareTo(BigDecimal.ZERO) < 0) throw new ValidationException("Invalid base amount.");
        if (penaltyRate == null || penaltyRate.compareTo(BigDecimal.ZERO) < 0 || penaltyRate.compareTo(new BigDecimal("100")) > 0) {
            throw new ValidationException("Invalid penalty rate.");
        }
        if (penaltyAmount == null || penaltyAmount.compareTo(BigDecimal.ZERO) < 0 || penaltyAmount.scale() > 2) {
            throw new ValidationException("Invalid penalty amount.");
        }
    }

    @Override
    public String getSummary() {
        return "[" + penaltyId + "] " + penaltyType + " | Amt=" + penaltyAmount;
    }

    @Override
    public void printDetails() {
        System.out.println("Penalty ID: " + penaltyId + " | Obligation: " + (obligation != null ? obligation.getId() : "N/A")
                + " | Type: " + penaltyType + " | Base: " + baseAmount + " | Rate: " + penaltyRate + "% | Amount: " + penaltyAmount);
    }
}
