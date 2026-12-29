package com.testDemoWebshop.tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.pages.CheckoutOrderManagement;
import com.testDemoWebshop.utils.AssertUtils;
import org.testng.annotations.Test;

public class CheckoutOrderManagementTest extends BaseTest {

    // This class changes account data, so it runs with its own new user
    @Override
    protected boolean usesOwnUser() {
        return true;
    }

    /*1.Block checkout when Terms of Service are not accepted */
    @Test(priority = 1) // TC_CHK_01
    public void checkoutBlockedWithoutTerms() {
        CheckoutOrderManagement cart = prepareCart();
        cart.clickCheckoutWithoutTerms();
        AssertUtils.assertTrue(cart.isTermsWarningDisplayed(), "Terms of service warning is displayed");
    }
     /*2.Open cart only after quantity updates*/
    @Test(priority = 2) // TC_CHK_02
    public void cartOpensAfterQtyUpdates() {
        prepareCart();
        Page page = DriverManager.getPage();
        AssertUtils.assertTrue(page.url().contains("/cart"), "Shopping cart page is open");
        AssertUtils.assertTrue(page.locator(".cart-footer").isVisible(), "Cart footer is displayed");
        AssertUtils.assertTrue(page.locator("button#checkout").isVisible(), "Checkout button is displayed");
    }
     /*3.Accept terms and route tocheckout or guest checkout*/
    @Test(priority = 3) // TC_CHK_03
    public void acceptTermsRoutesToCheckout() {
        CheckoutOrderManagement cart = prepareCart();
        cart.acceptTermsAndCheckout();
        String url = DriverManager.getPage().url();
        AssertUtils.assertTrue(url.contains("/onepagecheckout") || url.contains("/checkout"),
                "Checkout page is open after accepting terms");
    }
     /*4.Autofill guest billing address and advance step*/
    @Test(priority = 4) // TC_CHK_04
    public void guestBillingAutoFillAndAdvance() {
        prepareCheckout();
        Page page = DriverManager.getPage();
        fillBilling(page);
        clickAndWaitHidden(page, "#billing-buttons-container input.new-address-next-step-button");
        AssertUtils.assertFalse(page.locator("#billing-buttons-container input.new-address-next-step-button").isVisible(),
                "Billing step is completed");
    }
    /* 5. Advance shipping address and shipping method steps*/
    @Test(priority = 5) // TC_CHK_05
    public void shippingStepsAdvance() {
        CheckoutOrderManagement cart = prepareCheckout();
        cart.completeAddressAndShippingSteps();
        Page page = DriverManager.getPage();
        AssertUtils.assertTrue(
                page.locator("#payment-method-buttons-container input.payment-method-next-step-button").isVisible()
                        || page.locator("#confirm-order-buttons-container input.confirm-order-next-step-button").isVisible(),
                "Payment method or confirm order step is displayed"
        );
    }
     /*6.Complete end-to-end order and verify confirmation*/
    @Test(priority = 6) // TC_CHK_06
    public void endToEndOrderPlacement() {
        CheckoutOrderManagement cart = prepareCheckout();
        cart.completeAddressAndShippingSteps();
        cart.completePaymentAndConfirm();
        AssertUtils.assertTrue(cart.getOrderConfirmationMessage().contains("Your order has been successfully processed!"),
                "Order confirmation message is shown");
    }
     /* 7.Report timeout and validation errors on Billing step*/
    @Test(priority = 7) // TC_CHK_07
    public void billingValidationErrorThrowsException() {
        prepareCheckout();
        Page page = DriverManager.getPage();

        Locator addressSelect = page.locator("#billing-address-select");
        if (addressSelect.isVisible() && addressSelect.locator("option[value='']").count() > 0) {
            addressSelect.selectOption("");
        }

        Locator city = page.locator("#BillingNewAddress_City");
        Locator email = page.locator("#BillingNewAddress_Email");
        if (city.isVisible()) {
            city.fill("");
        } else if (email.isVisible()) {
            email.fill("");
        }

        Locator continueBtn = page.locator("#billing-buttons-container input.new-address-next-step-button");
        continueBtn.click();

        Locator validationError = page.locator(
                "#opc-billing .field-validation-error, #opc-billing .validation-summary-errors"
        ).first();
        validationError.waitFor(new Locator.WaitForOptions().setTimeout(5000));

        AssertUtils.assertTrue(
                validationError.isVisible(),
                "Billing validation error message is displayed"
        );
    }

    private CheckoutOrderManagement prepareCart() {
        Page page = DriverManager.getPage();
        String baseUrl = DriverManager.getMyTestData().getBaseUrl();
        if (baseUrl == null || baseUrl.isBlank()) {
            baseUrl = "https://demowebshop.tricentis.com/";
        }
        if (!baseUrl.endsWith("/")) {
            baseUrl += "/";
        }

        page.navigate(baseUrl + "books");
        page.locator(".product-item input[value='Add to cart']").first().click();

        Locator bar = page.locator("#bar-notification");
        bar.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(15000));
        if (bar.locator(".close").isVisible()) {
            bar.locator(".close").click();
        }
        bar.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN).setTimeout(15000));

        CheckoutOrderManagement cart = pages.checkoutOrderManagement;
        cart.openCart();
        return cart;
    }

    private CheckoutOrderManagement prepareCheckout() {
        CheckoutOrderManagement cart = prepareCart();
        cart.acceptTermsAndCheckout();
        return cart;
    }

    private void fillBilling(Page page) {
        fillIfBlank(page.locator("#BillingNewAddress_FirstName"), "Test");
        fillIfBlank(page.locator("#BillingNewAddress_LastName"), "User");
        fillIfBlank(page.locator("#BillingNewAddress_Email"), "test." + System.currentTimeMillis() + "@example.com");

        Locator country = page.locator("#BillingNewAddress_CountryId");
        if (country.isVisible() && ("0".equals(country.inputValue()) || country.inputValue().isBlank())) {
            country.selectOption("1");
        }
        Locator state = page.locator("#BillingNewAddress_StateProvinceId");
        if (state.isVisible() && state.locator("option").count() > 1 && "0".equals(state.inputValue())) {
            state.selectOption(new SelectOption().setIndex(1));
        }
        fillIfBlank(page.locator("#BillingNewAddress_City"), "Pune");
        fillIfBlank(page.locator("#BillingNewAddress_Address1"), "123 MG Road");
        fillIfBlank(page.locator("#BillingNewAddress_ZipPostalCode"), "411001");
        fillIfBlank(page.locator("#BillingNewAddress_PhoneNumber"), "9876543210");
    }

    private void fillIfBlank(Locator field, String value) {
        if (field.isVisible() && field.inputValue().isBlank()) {
            field.fill(value);
        }
    }

    private void clickAndWaitHidden(Page page, String selector) {
        Locator btn = page.locator(selector);
        btn.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        btn.click();
        btn.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN).setTimeout(15000));
    }
}