package com.dblaze.bankManagementSystem.service;

import com.dblaze.bankManagementSystem.model.Account;
import com.dblaze.bankManagementSystem.util.ValidationUtil;
import com.dblaze.bankManagementSystem.exception.*;

import java.util.HashMap;
import java.util.Map;

public class BankServiceImpl implements BankService {

    private Map<String, Account> accounts = new HashMap<>();

    @Override
    public void createAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
        System.out.println("Account created successfully!");
    }

    @Override
    public void deposit(String accNo, double amount) {
        if (!ValidationUtil.isValidAmount(amount)) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }

        Account acc = accounts.get(accNo);

        if (acc == null)
            throw new AccountNotFoundException("Account not found!");

        acc.deposit(amount);
        System.out.println("₹" + amount + " deposited successfully.");
    }

    @Override
    public void withdraw(String accNo, double amount) {
        if (!ValidationUtil.isValidAmount(amount)) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        Account acc = accounts.get(accNo);

        if (acc == null)
            throw new AccountNotFoundException("Account not found!");

        if (acc.getBalance() < amount)
            throw new InsufficientBalanceException("Not enough balance!");

        acc.withdraw(amount);
        System.out.println("₹" + amount + " withdrawn successfully.");
    }

    @Override
    public Account getAccount(String accNo) {
        Account acc = accounts.get(accNo);
        if (acc == null)
            throw new AccountNotFoundException("Account Not Found!");
        return acc;
    }

    public void transfer(String fromAcc, String toAcc, double amount) {
        withdraw(fromAcc, amount);
        deposit(toAcc, amount);
        System.out.println("Transfer successful!");
    }
}