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
import com.testDemoWebshop.utils.AssertUtils;
import com.testDemoWebshop.utils.WaitUtils;
import org.testng.annotations.Test;

public class WishlistTest extends BaseTest {

    // This class changes account data, so it runs with its own new user
    @Override
    protected boolean usesOwnUser() {
        return true;
    }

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
        AssertUtils.assertTrue(wishlistPage.isWishlistPageDisplayed(), "Wishlist page is open");
        AssertUtils.assertTrue(wishlistPage.isWishlistEmpty(), "Empty wishlist message is shown");
        AssertUtils.assertFalse(wishlistPage.areActionButtonsVisible(), "Action buttons should be hidden when wishlist is empty");
        AssertUtils.assertEquals(wishlistPage.getHeaderWishlistQty(), "(0)", "Header wishlist count should be (0)");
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

        AssertUtils.assertTrue(wishlistPage.getNotificationMessage().contains("The product has been added to your wishlist"),
                "Added to wishlist notification is shown");
        AssertUtils.assertEquals(wishlistPage.getHeaderWishlistQty(), "(1)", "Header wishlist count should be (1)");

        commanSection.clickWishlist();
        AssertUtils.assertTrue(wishlistPage.isProductInWishlist(TEST_PRODUCT), "Product is added to wishlist");
    }

    // 3. TC_WL_19: Remove Single Product
    @Test(priority = 3)
    public void verifyRemoveSingleProductFromWishlist() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        addTestProductToWishlist(commanSection, wishlistPage);
        commanSection.clickWishlist();
        AssertUtils.assertTrue(wishlistPage.isProductInWishlist(TEST_PRODUCT), "Product is added to wishlist");

        wishlistPage.removeProductByName(TEST_PRODUCT);
        AssertUtils.assertFalse(wishlistPage.isProductInWishlist(TEST_PRODUCT), "Product is removed from wishlist");
        AssertUtils.assertTrue(wishlistPage.isWishlistEmpty(), "Wishlist should be empty after removing the only item");
        AssertUtils.assertEquals(wishlistPage.getHeaderWishlistQty(), "(0)", "Header wishlist count should reset to (0)");
    }

    // 4. TC_WL_22: Move Product to Cart
    @Test(priority = 4)
    public void verifyMoveWishlistProductToCart() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        addTestProductToWishlist(commanSection, wishlistPage);
        commanSection.clickWishlist();
        AssertUtils.assertTrue(wishlistPage.isProductInWishlist(TEST_PRODUCT), "Product is in wishlist");

        wishlistPage.moveProductToCart(TEST_PRODUCT);
        AssertUtils.assertTrue(WaitUtils.isUrlContaining(page, "/cart"), "Shopping Cart opens after moving item");
        AssertUtils.assertTrue(WaitUtils.isVisible(page.locator("table.cart tbody tr", new Page.LocatorOptions().setHasText(TEST_PRODUCT)).first()),
                "Product is in Shopping Cart");
        AssertUtils.assertEquals(wishlistPage.getHeaderWishlistQty(), "(0)", "Wishlist count should be (0) after moving to cart");
    }

    // 5. TC_WL_07: Add Same Product Twice
    @Test(priority = 5)
    public void verifyAddSameProductTwiceIncrementsQty() {
        CommanSection commanSection = new CommanSection(page);
        WishlistPage wishlistPage = new WishlistPage(page);

        addTestProductToWishlist(commanSection, wishlistPage);
        addTestProductToWishlist(commanSection, wishlistPage);

        commanSection.clickWishlist();
        AssertUtils.assertEquals(wishlistPage.getWishlistItemCount(), 1, "Same product should not create duplicate rows");
        AssertUtils.assertEquals(wishlistPage.getProductQuantity(TEST_PRODUCT), "2", "Quantity should increment to 2");
        AssertUtils.assertEquals(wishlistPage.getHeaderWishlistQty(), "(2)", "Header wishlist count should be (2)");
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

        AssertUtils.assertEquals(wishlistPage.getProductQuantity(TEST_PRODUCT), "3", "Quantity is updated to 3");
        AssertUtils.assertEquals(wishlistPage.getProductSubtotal(TEST_PRODUCT), unitPrice * 3, 0.01,
                "Subtotal is recalculated");
        AssertUtils.assertEquals(wishlistPage.getHeaderWishlistQty(), "(3)", "Header wishlist count should be (3)");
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
            AssertUtils.assertTrue(wishlistPage.getProductSubtotal(TEST_PRODUCT) >= 0,
                    "Subtotal should not be negative");
        } else {
            AssertUtils.assertTrue(wishlistPage.isWishlistEmpty(), "Wishlist should be empty if item was removed");
        }

        // If item is still there, test setting quantity to 0 removes it
        if (wishlistPage.isProductInWishlist(TEST_PRODUCT)) {
            wishlistPage.updateProductQuantity(TEST_PRODUCT, "0");
            AssertUtils.assertTrue(wishlistPage.isWishlistEmpty(), "Setting quantity to 0 should remove the item");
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
        AssertUtils.assertTrue(WaitUtils.isUrlContaining(page, "/wishlist"), "User should stay on /wishlist when no checkbox is selected");
        AssertUtils.assertTrue(wishlistPage.isProductInWishlist(TEST_PRODUCT), "Product should remain in wishlist");
    }
}