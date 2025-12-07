package ru.mirea.egor.pr4.zadanie4_1.employer;

public class Employer {
    protected String firstName, lastName;
    protected double income; // годовой доход

    public Employer(String firstName, String lastName, double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.income = income;
    }

    public double getIncome() {
        return income;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
