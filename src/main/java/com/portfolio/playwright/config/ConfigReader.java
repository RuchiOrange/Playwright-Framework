package com.portfolio.playwright.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();
    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input != null) PROPERTIES.load(input);
        } catch (IOException e) { throw new RuntimeException("Unable to load config.properties", e); }
    }
    private ConfigReader() {}
    public static String get(String key, String defaultValue) { return System.getProperty(key, PROPERTIES.getProperty(key, defaultValue)); }
    public static boolean getBoolean(String key, boolean defaultValue) { return Boolean.parseBoolean(get(key, String.valueOf(defaultValue))); }
}
