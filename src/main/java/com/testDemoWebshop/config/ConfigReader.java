package com.testDemoWebshop.config;
/**
 * Read browser, URL, waits and execution settings from properties
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.testDemoWebshop.exceptions.FrameworkException;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (FileInputStream file = new FileInputStream(
                "src/test/resources/config/config.properties")) {

            properties.load(file);

        } catch (IOException e) {
            throw new FrameworkException("Failed to load config.properties", e);
        }
    }

    // A value given on the command line, for example -Dheadless=true, wins over config.properties
    public static String getProperty(String key) {
        String value = System.getProperty(key, properties.getProperty(key));

        if (value == null) {
            throw new FrameworkException("Missing key in config.properties: " + key);
        }

        return value.trim();
    }

    public static int getInt(String key) {
        String value = getProperty(key);

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new FrameworkException(
                    "'" + key + "' in config.properties must be a number, but is: " + value, e);
        }
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(getProperty(key));
    }
}
