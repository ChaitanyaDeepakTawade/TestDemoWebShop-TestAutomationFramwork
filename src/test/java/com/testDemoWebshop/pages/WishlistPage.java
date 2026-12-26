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

public class WishlistPage extends BasePage {

    private final Locator WISHLIST_HEADER;
    private final Locator WISHLIST_TABLE_ROWS;
    private final Locator REMOVE_CHECKBOXES;
    private final Locator UPDATE_WISHLIST_BUTTON;
    private final Locator ADD_TO_CART_BUTTON;
    private final Locator WISHLIST_QTY_HEADER;
    private final Locator NOTIFICATION_BAR;

    public WishlistPage(Page page) {
        super(page);

        WISHLIST_HEADER = page.locator(".page-title h1");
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
        WISHLIST_HEADER.waitFor(new Locator.WaitForOptions().setTimeout(5000));
        return WISHLIST_HEADER.textContent().trim().equalsIgnoreCase("Wishlist");
    }

    public boolean isWishlistEmpty() {
        Log.info("Checking if Wishlist is empty");
        try {
            Locator emptyMsg = page.locator(".wishlist-page .page-body")
                    .getByText("The wishlist is empty!");
            emptyMsg.waitFor(new Locator.WaitForOptions().setTimeout(5000));
            return emptyMsg.isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areActionButtonsVisible() {
        return UPDATE_WISHLIST_BUTTON.isVisible() || ADD_TO_CART_BUTTON.isVisible();
    }

    public int getWishlistItemCount() {
        int count = WISHLIST_TABLE_ROWS.count();
        Log.info("Current number of rows in Wishlist table: " + count);
        return count;
    }

    public String getHeaderWishlistQty() {
        String qty = WISHLIST_QTY_HEADER.textContent().trim();
        Log.info("Header Wishlist quantity: " + qty);
        return qty;
    }

    public String getNotificationMessage() {
        NOTIFICATION_BAR.waitFor(new Locator.WaitForOptions().setTimeout(5000));
        String msg = NOTIFICATION_BAR.textContent().trim();
        Log.info("Notification message: " + msg);
        return msg;
    }

    public boolean isProductInWishlist(String productName) {
        Log.info("Checking if product is in Wishlist: " + productName);
        return WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName)).count() > 0;
    }

    public double getProductUnitPrice(String productName) {
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        String priceText = row.locator("td.unit-price span.product-unit-price").textContent().trim();
        return Double.parseDouble(priceText);
    }

    public double getProductSubtotal(String productName) {
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        String subtotalText = row.locator("td.subtotal span.product-subtotal").textContent().trim();
        return Double.parseDouble(subtotalText);
    }

    public String getProductQuantity(String productName) {
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        return row.locator("td.qty input.qty-input").inputValue().trim();
    }

    // Action Methods
    public void removeProductByName(String productName) {
        Log.info("Removing product from Wishlist: " + productName);
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        elements.click(row.locator("input[name='removefromcart']"));
        elements.click(UPDATE_WISHLIST_BUTTON);
    }

    public void updateProductQuantity(String productName, String newQty) {
        Log.info("Updating quantity for " + productName + " to " + newQty);
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        elements.enterText(row.locator("td.qty input.qty-input"), newQty);
        elements.click(UPDATE_WISHLIST_BUTTON);
    }

    public void moveProductToCart(String productName) {
        Log.info("Moving product from Wishlist to Cart: " + productName);
        Locator row = WISHLIST_TABLE_ROWS.filter(new Locator.FilterOptions().setHasText(productName));
        elements.click(row.locator("input[name='addtocart']"));
        elements.click(ADD_TO_CART_BUTTON);
    }

    public void clickAddToCartWithoutSelection() {
        Log.info("Clicking Add to cart without selecting any checkbox");
        elements.click(ADD_TO_CART_BUTTON);
    }

    public void removeAllProducts() {
        Log.info("Removing all products from Wishlist");
        int count = REMOVE_CHECKBOXES.count();
        for (int i = 0; i < count; i++) {
            elements.click(REMOVE_CHECKBOXES.nth(i));
        }
        if (count > 0) {
            elements.click(UPDATE_WISHLIST_BUTTON);
        }
    }
}