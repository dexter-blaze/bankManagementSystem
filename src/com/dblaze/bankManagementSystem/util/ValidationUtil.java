package com.dblaze.bankManagementSystem.util;

public class ValidationUtil {

    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}