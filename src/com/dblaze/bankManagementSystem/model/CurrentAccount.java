package com.dblaze.bankManagementSystem.model;

public class CurrentAccount extends Account {

    public CurrentAccount(String accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public double calculateInterest() {
        return 0; // No interest for current account
    }
}
