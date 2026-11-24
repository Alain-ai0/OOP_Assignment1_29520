package com.auca.interfaces;

public interface Validatable {
    public void validate(); // throws a ValidationException
    public void printDetails();
    public String getSummary();
}
