package com.dblaze.bankManagementSystem;

import com.dblaze.bankManagementSystem.model.Account;
import com.dblaze.bankManagementSystem.model.CurrentAccount;
import com.dblaze.bankManagementSystem.model.SavingsAccount;
import com.dblaze.bankManagementSystem.service.BankService;
import com.dblaze.bankManagementSystem.service.BankServiceImpl;
import com.dblaze.bankManagementSystem.util.IDGenerator;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bank = new BankServiceImpl();

        while (true) {

            System.out.println("\n===== BANKING SYSTEM MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transfer Money");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    System.out.print("Enter Account Type (1- Savings, 2- Current): ");
                    int type = sc.nextInt();

                    System.out.print("Enter initial balance: ");
                    double bal = sc.nextDouble();

                    String accNo = IDGenerator.generateId();
                    Account acc;

                    if (type == 1)
                        acc = new SavingsAccount(accNo, bal);
                    else
                        acc = new CurrentAccount(accNo, bal);

                    bank.createAccount(acc);

                    System.out.println("Your Account Number: " + accNo);
                    break;
                }

                case 2: {
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.next();

                    System.out.print("Enter Deposit Amount: ");
                    double amt = sc.nextDouble();

                    bank.deposit(accNo, amt);
                    break;
                }

                case 3: {
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.next();

                    System.out.print("Enter Withdraw Amount: ");
                    double amt = sc.nextDouble();

                    bank.withdraw(accNo, amt);
                    break;
                }

                case 4: {
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.next();

                    Account acc = bank.getAccount(accNo);
                    System.out.println("Current Balance: ₹" + acc.getBalance());
                    break;
                }

                case 5: {
                    System.out.print("Enter FROM Account Number: ");
                    String fromAcc = sc.next();

                    System.out.print("Enter TO Account Number: ");
                    String toAcc = sc.next();

                    System.out.print("Enter Amount: ");
                    double amt = sc.nextDouble();

                    bank.transfer(fromAcc, toAcc, amt);
                    break;
                }

                case 6: {
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);
                }

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}