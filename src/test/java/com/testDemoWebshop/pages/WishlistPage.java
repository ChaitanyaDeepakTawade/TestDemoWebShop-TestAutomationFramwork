package com.testDemoWebshop.pages;
/**
 * Object Repository - Wishlist Page
 * @author DivyanshGupta
 * @createdDate 24 Dec 2026
 * */
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.testDemoWebshop.base.BasePage;
import com.testDemoWebshop.utils.Log;
import com.testDemoWebshop.utils.WaitUtils;

public class WishlistPage extends BasePage {

    private final Locator WISHLIST_HEADER;
    private final Locator WISHLIST_CONTENT;
    private final Locator WISHLIST_TABLE_ROWS;
    private final Locator REMOVE_CHECKBOXES;
    private final Locator UPDATE_WISHLIST_BUTTON;
    private final Locator ADD_TO_CART_BUTTON;
    private final Locator WISHLIST_QTY_HEADER;
    private final Locator NOTIFICATION_BAR;

    public WishlistPage(Page page) {
        super(page);

        WISHLIST_HEADER = page.locator(".page-title h1");
        WISHLIST_CONTENT = page.locator(".wishlist-page .page-body");
        WISHLIST_TABLE_ROWS = page.locator("table.cart tbody tr.cart-item-row");
        REMOVE_CHECKBOXES = page.locator("input[name='removefromcart']");
        UPDATE_WISHLIST_BUTTON = page.locator("input[name='updatecart']");
        ADD_TO_CART_BUTTON = page.locator("input[name='addtocartbutton']");
        WISHLIST_QTY_HEADER = page.locator(".header-links a.ico-wishlist span.wishlist-qty");
        NOTIFICATION_BAR = page.locator("#bar-notification .content");
    }

    // Verification Methods
    public boolean isWishlistPageDisplayed() {
        Log.info("Checking if Wishlist page is displayed");
        WaitUtils.waitForVisible(WISHLIST_HEADER);
        return elements.getText(WISHLIST_HEADER).trim().equalsIgnoreCase("Wishlist");
    }

    public boolean isWishlistEmpty() {
        Log.info("Checking if Wishlist is empty");
        return WaitUtils.isVisible(WISHLIST_CONTENT.getByText("The wishlist is empty!"));
    }

    public boolean areActionButtonsVisible() {
        WaitUtils.waitForVisible(WISHLIST_CONTENT);
        return elements.isDisplayed(UPDATE_WISHLIST_BUTTON) || elements.isDisplayed(ADD_TO_CART_BUTTON);
    }

    public int getWishlistItemCount() {
        WaitUtils.waitForVisible(WISHLIST_CONTENT);
        int count = elements.getCount(WISHLIST_TABLE_ROWS);
        Log.info("Current number of rows in Wishlist table: " + count);
        return count;
    }

    public String getHeaderWishlistQty() {
        String qty = elements.getText(WISHLIST_QTY_HEADER).trim();
        Log.info("Header Wishlist quantity: " + qty);
        return qty;
    }

    public String getNotificationMessage() {
        WaitUtils.waitForVisible(NOTIFICATION_BAR);
        String msg = elements.getText(NOTIFICATION_BAR).trim();
        Log.info("Notification message: " + msg);
        return msg;
    }

    public boolean isProductInWishlist(String productName) {
        Log.info("Checking if product is in Wishlist: " + productName);
        WaitUtils.waitForVisible(WISHLIST_CONTENT);
        return elements.getCount(WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName))) > 0;
    }

    public double getProductUnitPrice(String productName) {
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        String priceText = elements.getText(row.locator("td.unit-price span.product-unit-price")).trim();
        return Double.parseDouble(priceText);
    }

    public double getProductSubtotal(String productName) {
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        String subtotalText = elements.getText(row.locator("td.subtotal span.product-subtotal")).trim();
        return Double.parseDouble(subtotalText);
    }

    public String getProductQuantity(String productName) {
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        return elements.getValue(row.locator("td.qty input.qty-input")).trim();
    }

    // Action Methods
    public void removeProductByName(String productName) {
        Log.info("Removing product from Wishlist: " + productName);
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        elements.click(row.locator("input[name='removefromcart']"));
        elements.clickAndWaitForReload(UPDATE_WISHLIST_BUTTON);
    }

    public void updateProductQuantity(String productName, String newQty) {
        Log.info("Updating quantity for " + productName + " to " + newQty);
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        elements.enterText(row.locator("td.qty input.qty-input"), newQty);
        elements.clickAndWaitForReload(UPDATE_WISHLIST_BUTTON);
    }

    public void moveProductToCart(String productName) {
        Log.info("Moving product from Wishlist to Cart: " + productName);
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        elements.click(row.locator("input[name='addtocart']"));
        elements.clickAndWaitForReload(ADD_TO_CART_BUTTON);
    }

    public void clickAddToCartWithoutSelection() {
        Log.info("Clicking Add to cart without selecting any checkbox");
        elements.clickAndWaitForReload(ADD_TO_CART_BUTTON);
    }

    public void removeAllProducts() {
        Log.info("Removing all products from Wishlist");
        WaitUtils.waitForVisible(WISHLIST_CONTENT);
        int count = elements.getCount(REMOVE_CHECKBOXES);
        for (int i = 0; i < count; i++) {
            elements.click(REMOVE_CHECKBOXES.nth(i));
        }
        if (count > 0) {
            elements.clickAndWaitForReload(UPDATE_WISHLIST_BUTTON);
        }
    }
}