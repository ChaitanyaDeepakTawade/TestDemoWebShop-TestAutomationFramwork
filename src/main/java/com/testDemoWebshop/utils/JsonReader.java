package com.testDemoWebshop.utils;

/**
 * Data Read from JSON File
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.testDemoWebshop.exceptions.FrameworkException;

import java.io.IOException;
import java.io.InputStream;

public class JsonReader {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static JsonNode readJson(String fileName) {
        try (InputStream input = JsonReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {
        	
            if (input == null) {
                throw new FrameworkException(
                        "Test data file not found: " + fileName);
            }

            return mapper.readTree(input);

        } catch (IOException e) {
            throw new FrameworkException("Test data file is not valid JSON: " + fileName, e);
        }
    }
}
