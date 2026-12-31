package com.testDemoWebshop.pages;

/**
 * Page Object - Shopping Cart Page
 *
 * @author Samruddhi
 * @createdDate 23 Dec 2026
 */

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

import com.testDemoWebshop.base.BasePage;
import com.testDemoWebshop.utils.Log;
import com.testDemoWebshop.utils.WaitUtils;

public class ShoppingCartPage extends BasePage {

    // Page level locators
    private final Locator HEADER_TEXT;
    private final Locator ACTIVE_STEP;
    private final Locator ORDER_SUMMARY_CONTENT;
    private final Locator TOP_CART_LINK;

    // Product page locators
    private final Locator ADD_TO_CART_BUTTON;
    private final Locator SUCCESS_NOTIFICATION;

    // Cart locators
    private final Locator CART_ITEM_ROWS;
    private final Locator UPDATE_CART_BUTTON;
    private final Locator CONTINUE_SHOPPING_BUTTON;
    private final Locator TERMS_OF_SERVICE_CHECKBOX;
    private final Locator CHECKOUT_BUTTON;

    // Row level locators (used inside a cart item row)
    private final Locator QUANTITY_INPUT;
    private final Locator REMOVE_CHECKBOX;
    private final Locator UNIT_PRICE;
    private final Locator SUBTOTAL;

    public ShoppingCartPage(Page page) {

        super(page);

        HEADER_TEXT = page.locator(".page-title h1");
        ACTIVE_STEP = page.locator(".order-progress .active-step");
        ORDER_SUMMARY_CONTENT = page.locator(".order-summary-content");
        TOP_CART_LINK = page.locator("#topcartlink a");

        ADD_TO_CART_BUTTON = page.locator("input[id^='add-to-cart-button-']");
        SUCCESS_NOTIFICATION = page.locator("#bar-notification.success");

        CART_ITEM_ROWS = page.locator("tr.cart-item-row");
        UPDATE_CART_BUTTON = page.locator("input[name='updatecart']");
        CONTINUE_SHOPPING_BUTTON = page.locator("input[name='continueshopping']");
        TERMS_OF_SERVICE_CHECKBOX = page.locator("#termsofservice");
        CHECKOUT_BUTTON = page.locator("#checkout");

        QUANTITY_INPUT = page.locator("input.qty-input");
        REMOVE_CHECKBOX = page.locator("input[name='removefromcart']");
        UNIT_PRICE = page.locator(".product-unit-price");
        SUBTOTAL = page.locator(".product-subtotal");
    }


    public void openCart() {

        Log.info("Opening Shopping Cart");
        elements.click(TOP_CART_LINK);
    }

    public void addProductToCart(String productUrl) {

        Log.info("Adding Product To Cart : " + productUrl);
        page.navigate(productUrl);
        elements.click(ADD_TO_CART_BUTTON);
        WaitUtils.waitForVisible(SUCCESS_NOTIFICATION);
    }


    public String getHeaderText() {

        Log.info("Getting Shopping Cart Header Text");
        return elements.getText(HEADER_TEXT);
    }


    public String getOrderSummaryText() {

        Log.info("Getting Order Summary Text");
        return elements.getText(ORDER_SUMMARY_CONTENT).trim();
    }

    public boolean isCartEmpty() {

        return getOrderSummaryText().contains("Your Shopping Cart is empty!");
    }


    // Dynamic locator: depends on the product name, so it is built here
    private Locator getItemRow(String productName) {

        return CART_ITEM_ROWS.filter(new Locator.FilterOptions()
                .setHas(page.getByText(productName,
                        new Page.GetByTextOptions().setExact(true))));
    }

    public int getCartItemCount() {

        Log.info("Getting Cart Item Count");
        WaitUtils.waitForVisible(ORDER_SUMMARY_CONTENT);
        return elements.getCount(CART_ITEM_ROWS);
    }

    public String getQuantity(String productName) {

        Log.info("Getting Quantity of " + productName);
        return elements.getValue(getItemRow(productName).locator(QUANTITY_INPUT));
    }

    public void updateQuantity(String productName, int quantity) {

        Log.info("Updating Quantity of " + productName + " to " + quantity);
        elements.enterText(getItemRow(productName).locator(QUANTITY_INPUT),
                String.valueOf(quantity));
        elements.clickAndWaitForReload(UPDATE_CART_BUTTON);
    }

    public void removeItem(String productName) {

        Log.info("Removing Item : " + productName);
        elements.click(getItemRow(productName).locator(REMOVE_CHECKBOX));
        elements.clickAndWaitForReload(UPDATE_CART_BUTTON);
    }

    public String getUnitPrice(String productName) {

        Log.info("Getting Unit Price of " + productName);
        return elements.getText(getItemRow(productName).locator(UNIT_PRICE));
    }

    public String getSubTotal(String productName) {

        Log.info("Getting Subtotal of " + productName);
        return elements.getText(getItemRow(productName).locator(SUBTOTAL));
    }


    public void clickContinueShopping() {

        Log.info("Clicking Continue Shopping Button");
        elements.click(CONTINUE_SHOPPING_BUTTON);
    }

    public void acceptTermsOfService() {

        Log.info("Accepting Terms of Service");
        elements.click(TERMS_OF_SERVICE_CHECKBOX);
    }

    public void clickCheckout() {

        Log.info("Clicking Checkout Button");
        elements.click(CHECKOUT_BUTTON);
    }
}
