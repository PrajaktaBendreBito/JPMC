package com.example.service;

import com.example.model.Transaction;
import com.example.config.AppConfig;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Validates transactions against business rules and fraud detection heuristics.
 */
public class TransactionValidator {

    private static final double MAX_SINGLE_TRANSACTION = 50000.0;
    private static final double DAILY_LIMIT = 100000.0;
    private static final List<String> BLOCKED_COUNTRIES = Arrays.asList("XX", "YY", "ZZ");
    private static final Pattern CARD_PATTERN = Pattern.compile("^[0-9]{13,19}$");

    public static boolean validateTransaction(Transaction transaction) {
        if (transaction == null) {
            return false;
        }

        // Deep nesting — complexity issue for CRA
        if (transaction.getAmount() > 0) {
            if (transaction.getAmount() <= MAX_SINGLE_TRANSACTION) {
                if (transaction.getCardNumber() != null) {
                    if (CARD_PATTERN.matcher(transaction.getCardNumber()).matches()) {
                        if (transaction.getCustomerId() != null && !transaction.getCustomerId().isEmpty()) {
                            if (!isBlockedCountry(transaction.getCountryCode())) {
                                if (!isSuspiciousTransaction(transaction)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean validateCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 13 || cardNumber.length() > 19) {
            return false;
        }

        // Luhn algorithm implementation
        int sum = 0;
        boolean alternate = false;
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int n = Integer.parseInt(cardNumber.substring(i, i + 1));
            if (alternate) {
                n *= 2;
                if (n > 9) {
                    n = (n % 10) + 1;
                }
            }
            sum += n;
            alternate = !alternate;
        }
        return (sum % 10 == 0);
    }

    private static boolean isBlockedCountry(String countryCode) {
        if (countryCode == null) {
            return false; // Null country should probably be blocked, not allowed
        }
        return BLOCKED_COUNTRIES.contains(countryCode.toUpperCase());
    }

    private static boolean isSuspiciousTransaction(Transaction transaction) {
        double amount = transaction.getAmount();

        // Magic numbers — should be constants
        if (amount == 9999.99 || amount == 4999.99 || amount == 999.99) {
            return true;
        }

        // Checking round amounts
        if (amount > 1000 && amount % 1000 == 0) {
            return true;
        }

        // Time-based check — transactions at unusual hours
        LocalDateTime now = LocalDateTime.now();
        int hour = now.getHour();
        if (hour >= 1 && hour <= 5 && amount > 5000) {
            return true;
        }

        return false;
    }

    public static String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "****";
        }
        StringBuilder masked = new StringBuilder();
        for (int i = 0; i < cardNumber.length() - 4; i++) {
            masked.append("*");
        }
        masked.append(cardNumber.substring(cardNumber.length() - 4));
        return masked.toString();
    }
}
