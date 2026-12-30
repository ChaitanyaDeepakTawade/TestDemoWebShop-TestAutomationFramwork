package com.testDemoWebshop.config;
/**
 * Read browser, URL, waits and execution settings from properties
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try {
            FileInputStream file = new FileInputStream(
                "src/test/resources/config/config.properties"
            );

            properties.load(file);
            file.close();

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    // A value given on the command line, for example -Dheadless=true, wins over config.properties
    public static String getProperty(String key) {
        return System.getProperty(key, properties.getProperty(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(getProperty(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(getProperty(key));
    }
}
