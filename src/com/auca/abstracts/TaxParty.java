package com.auca.abstracts;
import com.auca.exceptions.ValidationException;
import com.auca.interfaces.*;
import org.w3c.dom.ls.LSOutput;

import java.time.LocalDate;

public abstract class TaxParty implements Identifiable, Validatable{
    private String partyId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;

    protected TaxParty() {
        this("p-0000", "Unknown", "Party", "none@example.com", "0000000000", LocalDate.of(1990, 1, 1));
    }

    protected TaxParty(String partyId, String firstName, String lastName, String email, String phoneNumber, LocalDate dateOfBirth) {
        this.partyId = partyId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
    }

    public String getPartyId() {
        return partyId;
    }

    public void setPartyId(String partyId) {
        this.partyId = partyId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @Override
    public String getId() {return partyId; }

    @Override
    public String getDisplayName() {
        return (firstName == null ? "" : firstName) + " " + (lastName == null ? "" : lastName);
    }

    @Override
    public boolean isActive() { return true; }

    @Override
    public void validate() throws ValidationException {
        if (partyId == null || partyId.trim().length() < 4 || partyId.trim().length() > 30) {
            throw new ValidationException("Party ID must be 4 to 30 characters.");
        }
        if (firstName == null || firstName.trim().length() < 2 || firstName.trim().length() > 60) {
            throw new ValidationException("First name must be 2 to 60 characters.");
        }
        if (lastName == null || lastName.trim().length() < 2 || lastName.trim().length() > 60) {
            throw new ValidationException("Last name must be 2 to 60 characters.");
        }
        if (phoneNumber == null || !phoneNumber.trim().matches("\\+?\\d{10,15}")) {
            throw new ValidationException("Phone number must be 10 to 15 digits or have an optional + in front ");
        }
        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())) {
            throw new ValidationException("Date of birth can't be null or in the future");
        }
    }

    @Override
    public String getSummary() {
        return "Id: [" + partyId + "]" + getDisplayName().trim() + " Email: (" + email + ")";
    }

    @Override
    public void printDetails() {
        System.out.println("Party ID: " + partyId + " | Name: " + getDisplayName().trim() + " | Email: " + email + " | Phone: " + phoneNumber + " | Date Of Birth: " + dateOfBirth);
    }
}
