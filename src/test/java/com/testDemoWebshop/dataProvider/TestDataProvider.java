package com.testDemoWebshop.dataProvider;

/**
 * Test data provider.
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import org.testng.annotations.DataProvider;
import com.fasterxml.jackson.databind.JsonNode;
import com.testDemoWebshop.utils.JsonReader;

public class TestDataProvider {

    @DataProvider(name = "loginData")
    public static Object[][] loginData() {

        JsonNode data = JsonReader.readJson("loginData.json");

        return new Object[][] {
            {
                data.get("validUser").get("username").asText(),
                data.get("validUser").get("password").asText()
            },
            {
                data.get("invalidUser").get("username").asText(),
                data.get("invalidUser").get("password").asText()
            }
        };
    }
}
