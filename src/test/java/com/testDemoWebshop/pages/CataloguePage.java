package com.testDemoWebshop.pages;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import com.testDemoWebshop.base.BasePage;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.model.Enumerations.PriceFilter;
import com.testDemoWebshop.model.Enumerations.ProductAttribute;
import com.testDemoWebshop.model.Enumerations.SortOption;
import com.testDemoWebshop.utils.Log;
import com.testDemoWebshop.utils.WaitUtils;

/**
 * Page Object - Catalogue Page (product list of a category)
 *
 * Selected options and displayed products are saved in TestDataSet at run time.
 *
 * @author ChaitanyaTawade
 * @createdDate 29 Dec 2026
 */

public class CataloguePage extends BasePage {

    // Catalogue options
    private final Locator HEADER_TEXT;
    private final Locator SORT_BY_DROPDOWN;
    private final Locator PAGE_SIZE_DROPDOWN;
    private final Locator SELECTED_PRICE_FILTER;
    private final Locator REMOVE_PRICE_FILTER_LINK;

    // Product list
    private final Locator PRODUCT_ITEMS;
    private final Locator CURRENT_PAGE;
    private final Locator NEXT_PAGE_LINK;

    // Product details page
    private final Locator DETAILS_PRODUCT_NAME;
    private final Locator DETAILS_PRODUCT_PRICE;

    public CataloguePage(Page page) {

        super(page);

        HEADER_TEXT = page.locator(".page-title h1");
        SORT_BY_DROPDOWN = page.locator("#products-orderby");
        PAGE_SIZE_DROPDOWN = page.locator("#products-pagesize");
        SELECTED_PRICE_FILTER = page.locator(".selected-price-range");
        REMOVE_PRICE_FILTER_LINK = page.locator(".remove-price-range-filter");

        PRODUCT_ITEMS = page.locator(".product-item");
        CURRENT_PAGE = page.locator(".pager .current-page");
        NEXT_PAGE_LINK = page.locator(".pager .next-page a");

        DETAILS_PRODUCT_NAME = page.locator(".product-name h1");
        DETAILS_PRODUCT_PRICE = page.locator(".product-price span");
    }

    public String getHeaderText() {

        Log.info("Getting Catalogue Header Text");
        return elements.getText(HEADER_TEXT).trim();
    }

    // Sort By
    public void sortBy(SortOption option) {

        Log.info("Sorting Products By : " + option);
        elements.selectByText(SORT_BY_DROPDOWN, option.displayName());
        WaitUtils.waitForUrlContains(page, "orderby=" + option.urlValue());
        DriverManager.getMyTestData().setSortBy(option);
    }

    public String getSelectedSortOption() {

        return elements.getSelectedText(SORT_BY_DROPDOWN).trim();
    }

    // Display Per Page
    public void selectPageSize(int pageSize) {

        Log.info("Selecting Products Per Page : " + pageSize);
        elements.selectByText(PAGE_SIZE_DROPDOWN, String.valueOf(pageSize));
        WaitUtils.waitForUrlContains(page, "pagesize=" + pageSize);
        DriverManager.getMyTestData().setPageSize(pageSize);
    }

    public String getSelectedPageSize() {

        return elements.getSelectedText(PAGE_SIZE_DROPDOWN).trim();
    }

    // Filter By Price
    public void filterByPrice(PriceFilter filter) {

        Log.info("Filtering Products By Price : " + filter);
        elements.click(page.locator(
                ".price-range-selector a[href*='price=" + filter.urlValue() + "']"));
        WaitUtils.waitForUrlContains(page, "price=" + filter.urlValue());
        DriverManager.getMyTestData().setPriceFilter(filter);
    }

    public String getSelectedPriceFilter() {

        return elements.getText(SELECTED_PRICE_FILTER).trim();
    }

    public void removePriceFilter() {

        Log.info("Removing Price Filter");
        elements.click(REMOVE_PRICE_FILTER_LINK);
        WaitUtils.waitForUrl(page, url -> !url.contains("price="), "without price filter");
        DriverManager.getMyTestData().setPriceFilter(null);
    }

    // Paging
    public boolean isNextPageDisplayed() {

        return elements.isDisplayed(NEXT_PAGE_LINK);
    }

    public void clickNextPage() {

        int nextPage = Integer.parseInt(elements.getText(CURRENT_PAGE).trim()) + 1;

        Log.info("Opening Catalogue Page : " + nextPage);
        elements.click(NEXT_PAGE_LINK);
        WaitUtils.waitForUrlContains(page, "pagenumber=" + nextPage);
    }

    // Product Details

    /** Saves the products of the current page in TestDataSet, replacing earlier ones. */
    public Map<String, Map<ProductAttribute, String>> saveDisplayedProducts() {

        Map<String, Map<ProductAttribute, String>> products = new LinkedHashMap<>();
        readDisplayedProducts(products);

        return saveToTestData(products);
    }

    /** Saves the products of this page and all next pages in TestDataSet. */
    public Map<String, Map<ProductAttribute, String>> saveProductsFromAllPages() {

        Map<String, Map<ProductAttribute, String>> products = new LinkedHashMap<>();
        readDisplayedProducts(products);

        while (isNextPageDisplayed()) {
            clickNextPage();
            readDisplayedProducts(products);
        }

        return saveToTestData(products);
    }

    public void openProduct(String productName) {

        Log.info("Opening Product : " + productName);
        elements.click(PRODUCT_ITEMS.getByText(productName,
                new Locator.GetByTextOptions().setExact(true)));
    }

    public String getDetailsProductName() {

        return elements.getText(DETAILS_PRODUCT_NAME).trim();
    }

    public String getDetailsProductPrice() {

        return elements.getText(DETAILS_PRODUCT_PRICE).trim();
    }

    private void readDisplayedProducts(Map<String, Map<ProductAttribute, String>> products) {

        for (Locator item : elements.getElements(PRODUCT_ITEMS)) {

            Map<ProductAttribute, String> attributes = new EnumMap<>(ProductAttribute.class);

            attributes.put(ProductAttribute.PRICE,
                    elements.getText(item.locator(".actual-price")).trim());

            // Only discounted products have an old price
            Locator oldPrice = item.locator(".old-price");
            if (elements.isDisplayed(oldPrice)) {
                attributes.put(ProductAttribute.OLD_PRICE, elements.getText(oldPrice).trim());
            }

            // Example: "width: 78%" is saved as "78%"
            String ratingStyle = elements.getAttribute(item.locator(".rating div"), "style");
            attributes.put(ProductAttribute.RATING,
                    ratingStyle.replace("width:", "").replace(";", "").trim());

            String name = elements.getText(item.locator(".product-title a")).trim();
            products.put(uniqueName(products, name), attributes);
        }
    }

    // The shop can list two products with the same name. A Map key must be unique,
    // so the second one is saved as "Name (2)" instead of replacing the first.
    private String uniqueName(Map<String, Map<ProductAttribute, String>> products, String name) {

        String key = name;

        for (int number = 2; products.containsKey(key); number++) {
            key = name + " (" + number + ")";
        }

        return key;
    }

    private Map<String, Map<ProductAttribute, String>> saveToTestData(
            Map<String, Map<ProductAttribute, String>> products) {

        DriverManager.getMyTestData().setProducts(products);
        Log.info("Saved Products : " + products);

        return products;
    }
}
