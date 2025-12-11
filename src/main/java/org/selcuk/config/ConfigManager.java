package org.selcuk.config;

import org.aeonbits.owner.ConfigCache;

public class ConfigManager {
    /**
     * Private constructor to prevent instantiation.
     * This class should only be accessed via static methods.
     */
    private ConfigManager() {
        throw new UnsupportedOperationException(
                "ConfigManager is a utility class and cannot be instantiated"
        );
    }

    /**
     * Gets the framework configuration instance.
     *
     * Uses ConfigCache to ensure only one instance is created and reused.
     * The configuration is lazily loaded on first access.
     *
     * @return FrameworkConfig instance with loaded properties
     */
    public static FrameworkConfig config() {
        return ConfigCache.getOrCreate(FrameworkConfig.class);
    }

    /**
     * Gets a configuration value with fallback.
     *
     * Functional programming pattern: provides a safe way to get config
     * values with a default fallback if the value is null or empty.
     *
     * @param value The configuration value to check
     * @param fallback The fallback value if original is null/empty
     * @return The value or fallback
     */
    public static String getOrDefault(String value, String fallback) {
        return (value == null || value.trim().isEmpty()) ? fallback : value;
    }

    /**
     * Checks if the framework is running in headless mode.
     *
     * @return true if headless mode is enabled
     */
    public static boolean isHeadless() {
        return config().headless();
    }

    /**
     * Checks if screenshot on failure is enabled.
     *
     * @return true if screenshot on failure is enabled
     */
    public static boolean shouldTakeScreenshotOnFailure() {
        return config().screenshotOnFailure();
    }

    /**
     * Checks if retry on failure is enabled.
     *
     * @return true if retry is enabled
     */
    public static boolean isRetryEnabled() {
        return config().retryEnabled();
    }

    /**
     * Gets the base URL with optional path appended.
     *
     * @param path Optional path to append to base URL
     * @return Complete URL
     */
    public static String getUrl(String path) {
        String baseUrl = config().baseUrl();
        if (path == null || path.isEmpty()) {
            return baseUrl;
        }
        // Ensure proper URL formation
        if (!baseUrl.endsWith("/") && !path.startsWith("/")) {
            return baseUrl + "/" + path;
        }
        if (baseUrl.endsWith("/") && path.startsWith("/")) {
            return baseUrl + path.substring(1);
        }
        return baseUrl + path;
    }

    /**
     * Gets browser viewport dimensions as an array.
     *
     * @return int array [width, height]
     */
    public static int[] getViewportSize() {
        return new int[]{
                config().browserWidth(),
                config().browserHeight()
        };
    }

    /**
     * Resets the configuration cache.
     * Useful for testing or when configuration needs to be reloaded.
     */
    public static void resetCache() {
        ConfigCache.clear();
    }
}
