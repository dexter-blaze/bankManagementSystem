package com.dblaze.bankManagementSystem.model;

public class Customer {
    private String customerId;
    private String name;
    private Account account;

    public Customer(String customerId, String name, Account account) {
        this.customerId = customerId;
        this.name = name;
        this.account = account;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public Account getAccount() {
        return account;
    }
}
