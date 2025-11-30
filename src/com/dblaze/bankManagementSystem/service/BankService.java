package com.dblaze.bankManagementSystem.service;

import com.dblaze.bankManagementSystem.model.Account;

public interface BankService {

    void createAccount(Account account);

    void deposit(String accountNumber, double amount);

    void withdraw(String accountNumber, double amount);

    Account getAccount(String accountNumber);

    void transfer(String fromAcc, String toAcc, double amount);
}
