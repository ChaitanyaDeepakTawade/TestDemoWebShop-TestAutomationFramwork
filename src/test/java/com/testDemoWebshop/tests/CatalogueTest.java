package com.testDemoWebshop.tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.testng.annotations.Test;

import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.dataProvider.TestDataProvider;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.model.Enumerations.PriceFilter;
import com.testDemoWebshop.model.Enumerations.ProductAttribute;
import com.testDemoWebshop.model.Enumerations.SortOption;
import com.testDemoWebshop.model.TestDataSet;
import com.testDemoWebshop.utils.AssertUtils;

/**
 * Test Class - Catalogue : Filter, Sort By and Display Per Page
 *
 * @author ChaitanyaTawade
 * @createdDate 29 Dec 2026
 */

public class CatalogueTest extends BaseTest {

   // Used  login context
    @Override
    protected boolean requiresAuthentication() {
        return true;
    }

    // 1. Product details saved from the list match the product page
    @Test(priority = 1)
    public void verifyProductDetailsMatchCatalogue() {

        openBooks();
        pages.cataloguePage.saveDisplayedProducts();

        TestDataSet testData = DriverManager.getMyTestData();
        AssertUtils.assertFalse(testData.getProducts().isEmpty(), "Books are displayed");

        String productName = testData.getProducts().keySet().iterator().next();
        pages.cataloguePage.openProduct(productName);

        AssertUtils.assertEquals(pages.cataloguePage.getDetailsProductName(), productName,
                "Product name on details page");
        AssertUtils.assertEquals(pages.cataloguePage.getDetailsProductPrice(),
                testData.getProductAttribute(productName, ProductAttribute.PRICE),
                "Product price on details page");
    }

    // 2. Sort by name and price
    @Test(priority = 2, dataProvider = "sortOptions", dataProviderClass = TestDataProvider.class)
    public void verifySortBy(SortOption sortOption) {

        openBooks();
        Set<String> namesBeforeSort = new HashSet<>(
                pages.cataloguePage.saveDisplayedProducts().keySet());

        pages.cataloguePage.sortBy(sortOption);
        pages.cataloguePage.saveDisplayedProducts();

        TestDataSet testData = DriverManager.getMyTestData();

        AssertUtils.assertEquals(pages.cataloguePage.getSelectedSortOption(),
                testData.getSortBy().displayName(), "Selected sort option");
        AssertUtils.assertEquals(testData.getProducts().keySet(), namesBeforeSort,
                "Sorting shows the same products");
        verifyProductOrder(testData);
    }

    // 3. Filter by price: expected products are worked out from the unfiltered list
    @Test(priority = 3, dataProvider = "priceFilters", dataProviderClass = TestDataProvider.class)
    public void verifyFilterByPrice(PriceFilter filter) {

        openBooks();
        pages.cataloguePage.saveDisplayedProducts();

        TestDataSet testData = DriverManager.getMyTestData();
        Set<String> expectedNames = namesInPriceRange(testData, filter);

        pages.cataloguePage.filterByPrice(filter);
        pages.cataloguePage.saveDisplayedProducts();

        AssertUtils.assertEquals(pages.cataloguePage.getSelectedPriceFilter(),
                testData.getPriceFilter().displayName(), "Selected price filter");
        AssertUtils.assertEquals(testData.getProducts().keySet(), expectedNames,
                "Products shown for filter " + filter);
    }

    // 4. Remove filter shows all products again
    @Test(priority = 4)
    public void verifyRemovePriceFilter() {

        openBooks();
        Map<String, Map<ProductAttribute, String>> allProducts =
                pages.cataloguePage.saveDisplayedProducts();

        pages.cataloguePage.filterByPrice(PriceFilter.OVER_50);
        AssertUtils.assertTrue(
                pages.cataloguePage.saveDisplayedProducts().size() < allProducts.size(),
                "Filter reduces the number of products");

        pages.cataloguePage.removePriceFilter();
        AssertUtils.assertEquals(pages.cataloguePage.saveDisplayedProducts(), allProducts,
                "All products are shown after removing the filter");
    }

    // 5. Sort keeps the selected filter
    @Test(priority = 5)
    public void verifySortWithPriceFilter() {

        openBooks();
        pages.cataloguePage.filterByPrice(PriceFilter.UNDER_25);
        Set<String> filteredNames = new HashSet<>(
                pages.cataloguePage.saveDisplayedProducts().keySet());

        pages.cataloguePage.sortBy(SortOption.PRICE_HIGH_TO_LOW);
        pages.cataloguePage.saveDisplayedProducts();

        TestDataSet testData = DriverManager.getMyTestData();

        AssertUtils.assertEquals(pages.cataloguePage.getSelectedPriceFilter(),
                testData.getPriceFilter().displayName(), "Filter is kept after sorting");
        AssertUtils.assertEquals(testData.getProducts().keySet(), filteredNames,
                "Filtered products are kept after sorting");
        verifyProductOrder(testData);
    }

    // 6. Display per page (Apparel & Shoes has more than 12 products)
    @Test(priority = 6, dataProvider = "pageSizes", dataProviderClass = TestDataProvider.class)
    public void verifyDisplayPerPage(int pageSize) {

        openApparelAndShoes();
        pages.cataloguePage.selectPageSize(pageSize);
        pages.cataloguePage.saveDisplayedProducts();

        TestDataSet testData = DriverManager.getMyTestData();

        AssertUtils.assertEquals(pages.cataloguePage.getSelectedPageSize(),
                String.valueOf(testData.getPageSize()), "Selected page size");
        AssertUtils.assertEquals(testData.getProducts().size(), testData.getPageSize(),
                "Number of products on the first page");
        AssertUtils.assertTrue(pages.cataloguePage.isNextPageDisplayed(),
                "Next page link is displayed");
    }

    // 7. Every page size gives the same products in total
    @Test(priority = 7)
    public void verifyNoProductIsMissingAcrossPages() {

        openApparelAndShoes();
        pages.cataloguePage.selectPageSize(12);
        Map<String, Map<ProductAttribute, String>> productsWithSize12 =
                pages.cataloguePage.saveProductsFromAllPages();

        openApparelAndShoes();
        pages.cataloguePage.selectPageSize(4);

        AssertUtils.assertEquals(pages.cataloguePage.saveProductsFromAllPages(),
                productsWithSize12, "Same products for page size 4 and 12");
    }

    // 8. Sort order continues on the next pages
    @Test(priority = 8)
    public void verifySortOrderAcrossPages() {

        openApparelAndShoes();
        pages.cataloguePage.sortBy(SortOption.PRICE_LOW_TO_HIGH);
        pages.cataloguePage.selectPageSize(4);
        pages.cataloguePage.saveProductsFromAllPages();

        TestDataSet testData = DriverManager.getMyTestData();

        AssertUtils.assertTrue(testData.getProducts().size() > testData.getPageSize(),
                "Products are shown on more than one page");
        verifyProductOrder(testData);
    }

    private void openBooks() {

        pages.commanSection.clickBooks();
        AssertUtils.assertEquals(pages.cataloguePage.getHeaderText(), "Books",
                "Books catalogue is open");
    }

    private void openApparelAndShoes() {

        pages.commanSection.clickApparelAndShoes();
        AssertUtils.assertEquals(pages.cataloguePage.getHeaderText(), "Apparel & Shoes",
                "Apparel & Shoes catalogue is open");
    }

    // Compares the saved products with a sorted copy
    private void verifyProductOrder(TestDataSet testData) {

        String message = "Products are sorted by " + testData.getSortBy();

        List<String> names = new ArrayList<>(testData.getProducts().keySet());
        List<String> sortedNames = new ArrayList<>(names);

        List<Double> prices = new ArrayList<>();
        for (String name : names) {
            prices.add(getPrice(testData, name));
        }
        List<Double> sortedPrices = new ArrayList<>(prices);

        switch (testData.getSortBy()) {

            case NAME_A_TO_Z:
                sortedNames.sort(String.CASE_INSENSITIVE_ORDER);
                AssertUtils.assertEquals(names, sortedNames, message);
                break;

            case NAME_Z_TO_A:
                sortedNames.sort(String.CASE_INSENSITIVE_ORDER.reversed());
                AssertUtils.assertEquals(names, sortedNames, message);
                break;

            case PRICE_LOW_TO_HIGH:
                Collections.sort(sortedPrices);
                AssertUtils.assertEquals(prices, sortedPrices, message);
                break;

            case PRICE_HIGH_TO_LOW:
                sortedPrices.sort(Collections.reverseOrder());
                AssertUtils.assertEquals(prices, sortedPrices, message);
                break;

            default:
                throw new IllegalArgumentException(
                        "No order check for sort option: " + testData.getSortBy());
        }
    }

    private Set<String> namesInPriceRange(TestDataSet testData, PriceFilter filter) {

        Set<String> names = new HashSet<>();

        for (String name : testData.getProducts().keySet()) {
            if (filter.includes(getPrice(testData, name))) {
                names.add(name);
            }
        }

        return names;
    }

    // Keeps only the number, for example "From 350.00" becomes 350.00
    private double getPrice(TestDataSet testData, String productName) {

        String price = testData.getProductAttribute(productName, ProductAttribute.PRICE);
        return Double.parseDouble(price.replaceAll("[^0-9.]", ""));
    }
}
