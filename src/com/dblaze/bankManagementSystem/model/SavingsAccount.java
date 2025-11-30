package com.dblaze.bankManagementSystem.model;

public class SavingsAccount extends Account {

    public SavingsAccount(String accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public double calculateInterest() {
        return balance * 0.04; // 4% interest
    }
}