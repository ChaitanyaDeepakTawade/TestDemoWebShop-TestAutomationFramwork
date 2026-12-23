package com.testDemoWebshop.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.utils.AssertUtils;

public class ShoppingCartTest extends BaseTest {

    private static final String PRODUCT_NAME = "Computing and Internet";
    private static final String PRODUCT_PATH = "computing-and-internet";

    @Override
    protected boolean requiresAuthentication() {
        return false;
    }

    private void addProductAndOpenCart() {

        pages.shoppingCartPage.addProductToCart(DriverManager.getMyTestData().getBaseUrl() + PRODUCT_PATH);
        pages.shoppingCartPage.openCart();
    }

    @Test
    void verifyAddToCart() {

        addProductAndOpenCart();

        Assert.assertEquals(String.valueOf(pages.shoppingCartPage.getCartItemCount()), "1", "Cart item count validation");
        Assert.assertEquals(pages.shoppingCartPage.getQuantity(PRODUCT_NAME), "1", "Added product quantity validation");
    }

    @Test
    void verifyRemoveFromCart() {

        addProductAndOpenCart();
        pages.shoppingCartPage.removeItem(PRODUCT_NAME);

        Assert.assertTrue(pages.shoppingCartPage.isCartEmpty(), "Shopping Cart should be empty after removing product");
    }

    @Test
    void verifyUpdateProductQuantity() {

        addProductAndOpenCart();
        pages.shoppingCartPage.updateQuantity(PRODUCT_NAME, 2);

        AssertUtils.assertEquals(pages.shoppingCartPage.getQuantity(PRODUCT_NAME), "2", "Updated quantity validation");
    }

    @Test
    void verifyCartPriceCalculation() {

        addProductAndOpenCart();
        pages.shoppingCartPage.updateQuantity(PRODUCT_NAME, 3);

        double unitPrice = Double.parseDouble(pages.shoppingCartPage.getUnitPrice(PRODUCT_NAME).trim());
        double subTotal = Double.parseDouble(pages.shoppingCartPage.getSubTotal(PRODUCT_NAME).trim());

        Assert.assertEquals(subTotal, unitPrice * 3, 0.01, "subtotal validation");
    }

    @Test
    void verifyCartValidation() {

        addProductAndOpenCart();

        Assert.assertEquals(pages.commanSection.getCurrentUrl(), DriverManager.getMyTestData().getBaseUrl() + "cart", "Verification of Shopping Cart Page is Open");
        Assert.assertEquals(pages.shoppingCartPage.getHeaderText(), "Shopping cart", "Shopping Cart header validation");
        Assert.assertFalse(pages.shoppingCartPage.isCartEmpty(), "Shopping Cart should not be empty");
    }

    @Test
    void verifyEmptyCartValidation() {

        pages.shoppingCartPage.openCart();

        Assert.assertEquals(pages.shoppingCartPage.getCartItemCount(), 0, "no items in shopping cart");
        Assert.assertTrue(pages.shoppingCartPage.isCartEmpty(), "cart is empty");
    }
}
