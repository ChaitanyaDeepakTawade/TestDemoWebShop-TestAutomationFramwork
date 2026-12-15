package com.testDemoWebshop.utils;

/**
 * Data Read from JSON File
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class JsonReader {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static JsonNode readJson(String fileName) {
        try (InputStream input = JsonReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {
        	
            if (input == null) {
                throw new RuntimeException(
                        "Test data file not found: " + fileName);
            }

            return mapper.readTree(input);

        } catch (Exception e) {
            throw new RuntimeException("Failed to read JSON data", e);
        }
    }
}
