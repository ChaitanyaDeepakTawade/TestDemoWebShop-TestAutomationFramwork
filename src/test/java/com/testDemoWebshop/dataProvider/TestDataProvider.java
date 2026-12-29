package com.testDemoWebshop.dataProvider;

/**
 * Test data provider.
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import org.testng.annotations.DataProvider;
import com.fasterxml.jackson.databind.JsonNode;
import com.testDemoWebshop.model.Enumerations.PriceFilter;
import com.testDemoWebshop.model.Enumerations.SortOption;
import com.testDemoWebshop.utils.JsonReader;

public class TestDataProvider {

    @DataProvider(name = "loginData")
    public static Object[][] loginData() {

        JsonNode data = JsonReader.readJson("loginData.json");

        return new Object[][] {
            {
                data.get("validUser").get("username").asText(),
                data.get("validUser").get("password").asText(),
                true
            },
            {
                data.get("invalidUser").get("username").asText(),
                data.get("invalidUser").get("password").asText(),
                false
            }
        };
    }

    @DataProvider(name = "sortOptions")
    public static Object[][] sortOptions() {

        return new Object[][] {
            { SortOption.NAME_A_TO_Z },
            { SortOption.NAME_Z_TO_A },
            { SortOption.PRICE_LOW_TO_HIGH },
            { SortOption.PRICE_HIGH_TO_LOW }
        };
    }

    @DataProvider(name = "priceFilters")
    public static Object[][] priceFilters() {

        return new Object[][] {
            { PriceFilter.UNDER_25 },
            { PriceFilter.FROM_25_TO_50 },
            { PriceFilter.OVER_50 }
        };
    }

    @DataProvider(name = "pageSizes")
    public static Object[][] pageSizes() {

        return new Object[][] { { 4 }, { 8 }, { 12 } };
    }
}
