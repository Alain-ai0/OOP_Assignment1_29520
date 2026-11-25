package com.auca.taxtype;
import com.auca.exceptions.ValidationException;
import com.auca.interfaces.*;

import java.math.BigDecimal;

public class TaxType implements Identifiable, Validatable{
    private String taxTypeId;
    private String taxCode;
    private String taxName;
    private BigDecimal rate;
    private String filingFrequency;
    private Boolean active;

    public TaxType() {}

    public TaxType(String taxTypeId, String taxCode, String taxName, BigDecimal rate, String filingFrequency, Boolean active) {
        this.taxTypeId = taxTypeId;
        this.taxCode = taxCode;
        this.taxName = taxName;
        this.rate = rate;
        this.filingFrequency = filingFrequency;
        this.active = active;
    }

    public String getTaxTypeId() {
        return taxTypeId;
    }

    public void setTaxTypeId(String taxTypeId) {
        this.taxTypeId = taxTypeId;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public String getTaxName() {
        return taxName;
    }

    public void setTaxName(String taxName) {
        this.taxName = taxName;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public String getFilingFrequency() {
        return filingFrequency;
    }

    public void setFilingFrequency(String filingFrequency) {
        this.filingFrequency = filingFrequency;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    @Override
    public String getId() {return taxTypeId;}

    @Override
    public String getDisplayName() { return taxCode + " - " + taxName + " (" + rate + "%)"; }

    @Override
    public boolean isActive() { return active; }

    @Override
    public void validate() throws ValidationException {
        if (taxTypeId == null || taxTypeId.trim().isEmpty()) throw new ValidationException("Tax Type ID required. ");
        if (taxCode == null || taxCode.trim().isEmpty()) throw new ValidationException("Tax code required.");
        if (taxName == null || taxName.trim().length() < 2) throw new ValidationException("Tax name required.");
        if (rate == null || rate.compareTo(BigDecimal.ZERO) < 0 || rate.compareTo(new BigDecimal("100")) > 0) {
            throw new ValidationException("Rate must be between 0 and 100 inclusive.");
        }
        if (!"MONTHLY".equalsIgnoreCase(filingFrequency) && !"QUARTERLY".equalsIgnoreCase(filingFrequency)
                && !"ANNUAL".equalsIgnoreCase(filingFrequency)) {
            throw new ValidationException("Filing frequency must be MONTHLY, QUARTERLY, or ANNUAL.");
        }
    }

    @Override
    public String getSummary() {
        return "[" + taxTypeId + "] " + taxCode + " (" + filingFrequency + ", " + rate + "%, active=" + active + ")";
     }

     @Override
    public void printDetails() {
         System.out.println("TaxType ID: " + taxTypeId + " | Code: " + taxCode + " | Name: " + taxName
                + " | Rate: " + rate + " % | Freq: " + filingFrequency + " | Active: " + active);
     }
}
