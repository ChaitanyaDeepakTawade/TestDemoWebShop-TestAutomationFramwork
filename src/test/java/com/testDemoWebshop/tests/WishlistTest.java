package com.testDemoWebshop.tests;

/**
 * Transactional Test Scripts - Wishlist Page
 * @author DivyanshGupta
 * @createdDate 24 Dec 2026
 * */
import com.microsoft.playwright.Page;
import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.pages.CommanSection;
import com.testDemoWebshop.pages.WishlistPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WishlistTest extends BaseTest {

    private static final String TEST_PRODUCT = "50's Rockabilly Polka Dot Top JR Plus Size";

    private void addTestProductToWishlist(CommanSection commanSection, WishlistPage wishlistPage) {
        commanSection.searchProduct(TEST_PRODUCT);
        page.locator(".product-title a", new Page.LocatorOptions().setHasText(TEST_PRODUCT))
                .first()
                .click();
        page.locator("input.add-to-wishlist-button").click();
        wishlistPage.getNotificationMessage();
    }

    // 1. TC_WL_03: Empty Wishlist State
    @Test(priority = 1)
    public void verifyEmptyWishlistMessage() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        commanSection.clickWishlist();
        Assert.assertTrue(wishlistPage.isWishlistPageDisplayed(), "Wishlist page did not open");
        Assert.assertTrue(wishlistPage.isWishlistEmpty(), "Expected empty wishlist message");
        Assert.assertFalse(wishlistPage.areActionButtonsVisible(), "Action buttons should be hidden when wishlist is empty");
        Assert.assertEquals(wishlistPage.getHeaderWishlistQty(), "(0)", "Header wishlist count should be (0)");
    }

    // 2. TC_WL_05: Add Single Product
    @Test(priority = 2)
    public void verifyAddSingleProductToWishlist() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        commanSection.searchProduct(TEST_PRODUCT);
        page.locator(".product-title a", new Page.LocatorOptions().setHasText(TEST_PRODUCT))
                .first()
                .click();
        page.locator("input.add-to-wishlist-button").click();

        Assert.assertTrue(wishlistPage.getNotificationMessage().contains("The product has been added to your wishlist"),
                "Success notification did not appear");
        Assert.assertEquals(wishlistPage.getHeaderWishlistQty(), "(1)", "Header wishlist count should be (1)");

        commanSection.clickWishlist();
        Assert.assertTrue(wishlistPage.isProductInWishlist(TEST_PRODUCT), "Product was not added to wishlist");
    }

    // 3. TC_WL_19: Remove Single Product
    @Test(priority = 3)
    public void verifyRemoveSingleProductFromWishlist() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        addTestProductToWishlist(commanSection, wishlistPage);
        commanSection.clickWishlist();
        Assert.assertTrue(wishlistPage.isProductInWishlist(TEST_PRODUCT), "Product was not added to wishlist");

        wishlistPage.removeProductByName(TEST_PRODUCT);
        Assert.assertFalse(wishlistPage.isProductInWishlist(TEST_PRODUCT), "Product was not removed from wishlist");
        Assert.assertTrue(wishlistPage.isWishlistEmpty(), "Wishlist should be empty after removing the only item");
        Assert.assertEquals(wishlistPage.getHeaderWishlistQty(), "(0)", "Header wishlist count should reset to (0)");
    }

    // 4. TC_WL_22: Move Product to Cart
    @Test(priority = 4)
    public void verifyMoveWishlistProductToCart() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        addTestProductToWishlist(commanSection, wishlistPage);
        commanSection.clickWishlist();
        Assert.assertTrue(wishlistPage.isProductInWishlist(TEST_PRODUCT), "Product not found in wishlist");

        wishlistPage.moveProductToCart(TEST_PRODUCT);
        Assert.assertTrue(page.url().contains("/cart"), "Did not redirect to Shopping Cart after moving item");
        Assert.assertTrue(page.locator("table.cart tbody tr", new Page.LocatorOptions().setHasText(TEST_PRODUCT)).count() > 0,
                "Product was not found in Shopping Cart");
        Assert.assertEquals(wishlistPage.getHeaderWishlistQty(), "(0)", "Wishlist count should be (0) after moving to cart");
    }

    // 5. TC_WL_07: Add Same Product Twice
    @Test(priority = 5)
    public void verifyAddSameProductTwiceIncrementsQty() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        addTestProductToWishlist(commanSection, wishlistPage);
        addTestProductToWishlist(commanSection, wishlistPage);

        commanSection.clickWishlist();
        Assert.assertEquals(wishlistPage.getWishlistItemCount(), 1, "Same product should not create duplicate rows");
        Assert.assertEquals(wishlistPage.getProductQuantity(TEST_PRODUCT), "2", "Quantity should increment to 2");
        Assert.assertEquals(wishlistPage.getHeaderWishlistQty(), "(2)", "Header wishlist count should be (2)");
    }

    // 6. TC_WL_11: Update Quantity & Subtotal
    @Test(priority = 6)
    public void verifyUpdateQuantityAndSubtotal() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        addTestProductToWishlist(commanSection, wishlistPage);
        commanSection.clickWishlist();

        double unitPrice = wishlistPage.getProductUnitPrice(TEST_PRODUCT);
        wishlistPage.updateProductQuantity(TEST_PRODUCT, "3");

        Assert.assertEquals(wishlistPage.getProductQuantity(TEST_PRODUCT), "3", "Quantity did not update to 3");
        Assert.assertEquals(wishlistPage.getProductSubtotal(TEST_PRODUCT), unitPrice * 3, 0.01,
                "Subtotal did not recalculate correctly");
        Assert.assertEquals(wishlistPage.getHeaderWishlistQty(), "(3)", "Header wishlist count should be (3)");
    }

    // 7. TC_WL_13: Set Quantity to 0 / Invalid (-2)
    @Test(priority = 7)
    public void verifyZeroQuantityAndInvalidInput() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        addTestProductToWishlist(commanSection, wishlistPage);
        commanSection.clickWishlist();

        // Check negative quantity does not produce a negative subtotal
        wishlistPage.updateProductQuantity(TEST_PRODUCT, "-2");
        if (wishlistPage.isProductInWishlist(TEST_PRODUCT)) {
            Assert.assertTrue(wishlistPage.getProductSubtotal(TEST_PRODUCT) >= 0,
                    "Subtotal should not be negative");
        } else {
            Assert.assertTrue(wishlistPage.isWishlistEmpty(), "Wishlist should be empty if item was removed");
        }

        // If item is still there, test setting quantity to 0 removes it
        if (wishlistPage.isProductInWishlist(TEST_PRODUCT)) {
            wishlistPage.updateProductQuantity(TEST_PRODUCT, "0");
            Assert.assertTrue(wishlistPage.isWishlistEmpty(), "Setting quantity to 0 should remove the item");
        }
    }

    // 8. TC_WL_24: Click 'Add to cart' With None Selected
    @Test(priority = 8)
    public void verifyAddToCartWithoutSelectionStaysOnWishlist() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        addTestProductToWishlist(commanSection, wishlistPage);
        commanSection.clickWishlist();

        wishlistPage.clickAddToCartWithoutSelection();
        Assert.assertTrue(page.url().contains("/wishlist"), "User should stay on /wishlist when no checkbox is selected");
        Assert.assertTrue(wishlistPage.isProductInWishlist(TEST_PRODUCT), "Product should remain in wishlist");
    }
}