package com.plants.qa.config;

/**
 * Central configuration for tests. Reads from system properties with defaults.
 */
public final class TestConfig {

    private TestConfig() {}

    private static String getProperty(String key, String defaultValue) {
        String value = System.getProperty(key);
        return value != null && !value.isEmpty() ? value : defaultValue;
    }

    public static String getBaseUrl() {
        return getProperty("webdriver.base.url", "http://localhost:8080");
    }

    public static String getRestBaseUrl() {
        return getProperty("rest.base.url", "http://localhost:8080");
    }

    public static String getAdminUsername() {
        return getProperty("admin.username", "admin");
    }

    public static String getAdminPassword() {
        return getProperty("admin.password", "admin123");
    }

    public static String getUserUsername() {
        return getProperty("user.username", "testuser");
    }

    public static String getUserPassword() {
        return getProperty("user.password", "test123");
    }
}
