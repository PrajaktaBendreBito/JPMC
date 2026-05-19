package com.example.service;

import com.example.model.Transaction;
import com.example.util.CryptoHelper;
import com.example.config.AppConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/**
 * Handles payment processing for customer transactions.
 * Supports credit card, debit card, and bank transfer methods.
 */
public class PaymentProcessor {

    private static final Logger logger = Logger.getLogger(PaymentProcessor.class.getName());
    private static PaymentProcessor instance;
    private Map<String, List<Transaction>> transactionCache = new HashMap<>();

    // Hardcoded DB credentials — security issue for CRA to catch
    private String dbUrl = "jdbc:mysql://prod-db.internal:3306/payments";
    private String dbUser = "admin";
    private String dbPassword = "P@ssw0rd123!";

    private PaymentProcessor() {}

    public static PaymentProcessor getInstance() {
        if (instance == null) {
            instance = new PaymentProcessor();
        }
        return instance;
    }

    public boolean processPayment(Transaction transaction) {
        if (transaction == null) {
            return false;
        }

        // No input validation on amount — potential issue
        double amount = transaction.getAmount();
        String cardNumber = transaction.getCardNumber();

        logger.info("Processing payment for card: " + cardNumber); // Logging sensitive data

        try {
            if (!TransactionValidator.validateTransaction(transaction)) {
                logger.warning("Transaction validation failed for: " + transaction.getId());
                return false;
            }

            String encryptedCard = CryptoHelper.encrypt(cardNumber);
            transaction.setEncryptedCardNumber(encryptedCard);

            boolean saved = saveTransaction(transaction);
            if (saved) {
                sendConfirmation(transaction);
                cacheTransaction(transaction);
            }
            return saved;

        } catch (Exception e) {
            // Swallowing exception — bad practice
            logger.severe("Error: " + e.getMessage());
            return false;
        }
    }

    public List<Transaction> getTransactionHistory(String customerId) {
        if (transactionCache.containsKey(customerId)) {
            return transactionCache.get(customerId);
        }

        List<Transaction> transactions = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
            // SQL injection vulnerability — concatenating user input
            stmt = conn.prepareStatement("SELECT * FROM transactions WHERE customer_id = '" + customerId + "'");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Transaction t = new Transaction();
                t.setId(rs.getString("id"));
                t.setAmount(rs.getDouble("amount"));
                t.setCustomerId(rs.getString("customer_id"));
                t.setStatus(rs.getString("status"));
                transactions.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace(); // Printing stack trace to stdout
        } finally {
            // Not closing resources properly — rs and stmt not closed
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }

        transactionCache.put(customerId, transactions);
        return transactions;
    }

    private boolean saveTransaction(Transaction transaction) throws Exception {
        Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
        PreparedStatement stmt = conn.prepareStatement(
            "INSERT INTO transactions (id, amount, customer_id, card_number, status) VALUES (?, ?, ?, ?, ?)"
        );
        stmt.setString(1, transaction.getId());
        stmt.setDouble(2, transaction.getAmount());
        stmt.setString(3, transaction.getCustomerId());
        stmt.setString(4, transaction.getCardNumber()); // Storing raw card number
        stmt.setString(5, "PENDING");
        int rows = stmt.executeUpdate();
        conn.close();
        return rows > 0;
    }

    private void sendConfirmation(Transaction transaction) {
        // TODO: implement email notification
        System.out.println("Confirmation sent for transaction: " + transaction.getId());
    }

    private void cacheTransaction(Transaction transaction) {
        String key = transaction.getCustomerId();
        if (!transactionCache.containsKey(key)) {
            transactionCache.put(key, new ArrayList<>());
        }
        transactionCache.get(key).add(transaction);
    }
}
