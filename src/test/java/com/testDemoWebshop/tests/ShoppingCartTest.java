package com.testDemoWebshop.tests;

import org.testng.annotations.Test;

import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.utils.AssertUtils;

public class ShoppingCartTest extends BaseTest {

    // This class changes account data, so it runs with its own new user
    @Override
    protected boolean usesOwnUser() {
        return true;
    }

    private static final String PRODUCT_NAME = "Computing and Internet";
    private static final String PRODUCT_PATH = "computing-and-internet";


    private void addProductAndOpenCart() {

        pages.shoppingCartPage.addProductToCart(DriverManager.getMyTestData().getBaseUrl() + PRODUCT_PATH);
        pages.shoppingCartPage.openCart();
    }

    @Test (priority = 1)
    void verifyAddToCart() {

        addProductAndOpenCart();

        AssertUtils.assertTrue(pages.shoppingCartPage.getCartItemCount() > 0,"Cart item count should be greater than zero");
        AssertUtils.assertEquals(pages.shoppingCartPage.getQuantity(PRODUCT_NAME), "1", "Added product quantity validation");
    }

    @Test (priority = 5)
    void verifyRemoveFromCart() {

        addProductAndOpenCart();
        pages.shoppingCartPage.removeItem(PRODUCT_NAME);

        AssertUtils.assertTrue(pages.shoppingCartPage.isCartEmpty(), "Shopping Cart should be empty after removing product");
    }

    @Test (priority = 2)
    void verifyUpdateProductQuantity() {

        addProductAndOpenCart();
        pages.shoppingCartPage.updateQuantity(PRODUCT_NAME, 2);

        AssertUtils.assertEquals(pages.shoppingCartPage.getQuantity(PRODUCT_NAME), "2", "Updated quantity validation");
    }

    @Test (priority = 3)
    void verifyCartPriceCalculation() {

        addProductAndOpenCart();
        pages.shoppingCartPage.updateQuantity(PRODUCT_NAME, 3);

        double unitPrice = Double.parseDouble(pages.shoppingCartPage.getUnitPrice(PRODUCT_NAME).trim());
        double subTotal = Double.parseDouble(pages.shoppingCartPage.getSubTotal(PRODUCT_NAME).trim());

        AssertUtils.assertEquals(subTotal, unitPrice * 3, 0.01, "Subtotal validation");
    }

    @Test (priority = 4)
    void verifyCartValidation() {

        addProductAndOpenCart();

        AssertUtils.assertEquals(pages.commanSection.getCurrentUrl(), DriverManager.getMyTestData().getBaseUrl() + "cart", "Verification of Shopping Cart Page is Open");
        AssertUtils.assertEquals(pages.shoppingCartPage.getHeaderText(), "Shopping cart", "Shopping Cart header validation");
        AssertUtils.assertFalse(pages.shoppingCartPage.isCartEmpty(), "Shopping Cart should not be empty");
    }

    @Test (priority = 6 ,dependsOnMethods = "verifyRemoveFromCart")
    void verifyEmptyCartValidation() {

        pages.shoppingCartPage.openCart();

        AssertUtils.assertEquals(pages.shoppingCartPage.getCartItemCount(), 0, "no items in shopping cart");
        AssertUtils.assertTrue(pages.shoppingCartPage.isCartEmpty(), "cart is empty");
    }
}
