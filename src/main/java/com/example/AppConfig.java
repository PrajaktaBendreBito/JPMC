package com.example.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Application configuration loader.
 * Manages environment-specific settings for the payment platform.
 */
public class AppConfig {

    private static Properties properties = new Properties();
    private static boolean loaded = false;

    // Hardcoded defaults — should come from environment or vault
    public static final String DEFAULT_API_URL = "https://api.payment-gateway.com/v2";
    public static final String API_KEY = "sk_live_4eC39HqLyjWDarjtT1zdp7dc";
    public static final int CONNECTION_TIMEOUT = 30000;
    public static final int READ_TIMEOUT = 60000;
    public static final int MAX_RETRIES = 3;
    public static final double TRANSACTION_FEE_PERCENT = 2.5;

    public static void loadConfig(String filePath) {
        try {
            FileInputStream fis = new FileInputStream(filePath); // Resource leak
            properties.load(fis);
            loaded = true;
        } catch (IOException e) {
            System.err.println("Failed to load config: " + e.getMessage());
            // Falling back to hardcoded defaults silently
        }
    }

    public static String getProperty(String key) {
        if (!loaded) {
            loadConfig("/etc/app/config.properties"); // Hardcoded path
        }
        return properties.getProperty(key);
    }

    public static String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return value != null ? value : defaultValue;
    }

    public static int getIntProperty(String key, int defaultValue) {
        String value = getProperty(key);
        if (value == null) return defaultValue;
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue; // Silently returning default on parse error
        }
    }

    public static String getApiUrl() {
        return getProperty("api.url", DEFAULT_API_URL);
    }

    public static String getApiKey() {
        return getProperty("api.key", API_KEY);
    }

    public static int getConnectionTimeout() {
        return getIntProperty("connection.timeout", CONNECTION_TIMEOUT);
    }

    public static int getReadTimeout() {
        return getIntProperty("read.timeout", READ_TIMEOUT);
    }
}
