package com.testDemoWebshop.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.testDemoWebshop.base.BasePage;
import com.testDemoWebshop.exceptions.FrameworkException;
import com.testDemoWebshop.utils.Log;
import com.testDemoWebshop.utils.WaitUtils;

public class CheckoutOrderManagement extends BasePage {

    private final Locator cartLink;
    private final Locator cartFooter;
    private final Locator cartTotals;
    private final Locator termsCheckbox;
    private final Locator checkoutButton;
    private final Locator termsWarningBox;
    private final Locator guestCheckoutButton;

    // Billing address
    private final Locator billingFirstName;
    private final Locator billingLastName;
    private final Locator billingEmail;
    private final Locator billingCountry;
    private final Locator billingState;
    private final Locator billingCity;
    private final Locator billingAddress1;
    private final Locator billingZip;
    private final Locator billingPhone;
    private final Locator billingContinueBtn;

    // Shipping / Method / Payment / Confirm
    private final Locator shippingAddressContinueBtn;
    private final Locator shippingMethodContinueBtn;
    private final Locator paymentMethodContinueBtn;
    private final Locator paymentInfoContinueBtn;
    private final Locator confirmOrderBtn;
    private final Locator orderConfirmationHeading;

    public CheckoutOrderManagement(Page page) {
        super(page);
        this.cartLink = page.locator("#topcartlink a");
        this.cartFooter = page.locator(".cart-footer");
        this.cartTotals = this.cartFooter.locator(".totals");
        this.termsCheckbox = page.locator("#termsofservice");
        this.checkoutButton = page.locator("button#checkout");
        this.termsWarningBox = page.locator("#terms-of-service-warning-box");
        this.guestCheckoutButton = page.locator("input.checkout-as-guest-button");

        this.billingFirstName = page.locator("#BillingNewAddress_FirstName");
        this.billingLastName = page.locator("#BillingNewAddress_LastName");
        this.billingEmail = page.locator("#BillingNewAddress_Email");
        this.billingCountry = page.locator("#BillingNewAddress_CountryId");
        this.billingState = page.locator("#BillingNewAddress_StateProvinceId");
        this.billingCity = page.locator("#BillingNewAddress_City");
        this.billingAddress1 = page.locator("#BillingNewAddress_Address1");
        this.billingZip = page.locator("#BillingNewAddress_ZipPostalCode");
        this.billingPhone = page.locator("#BillingNewAddress_PhoneNumber");
        this.billingContinueBtn = page.locator("#billing-buttons-container input.new-address-next-step-button");

        this.shippingAddressContinueBtn = page.locator("#shipping-buttons-container input.new-address-next-step-button");
        this.shippingMethodContinueBtn = page.locator("#shipping-method-buttons-container input.shipping-method-next-step-button");
        this.paymentMethodContinueBtn = page.locator("#payment-method-buttons-container input.payment-method-next-step-button");
        this.paymentInfoContinueBtn = page.locator("#payment-info-buttons-container input.payment-info-next-step-button");
        this.confirmOrderBtn = page.locator("#confirm-order-buttons-container input.confirm-order-next-step-button");
        this.orderConfirmationHeading = page.locator(".order-completed .title");
    }

    public void openCart() {
        // The header count changes from (0) after the product is added
        WaitUtils.waitForHidden(page.locator("#topcartlink .cart-qty")
                .filter(new Locator.FilterOptions().setHasText("(0)")));

        WaitUtils.waitForVisible(cartLink);
        elements.click(cartLink);
        WaitUtils.waitForUrl(page, url -> url.endsWith("/cart"), "/cart");
        WaitUtils.waitForVisible(cartFooter);
        WaitUtils.waitForVisible(cartTotals);
        WaitUtils.waitForVisible(checkoutButton);
    }

    public void acceptTermsAndCheckout() {
        WaitUtils.waitForVisible(termsCheckbox);
        if (!termsCheckbox.isChecked()) {
            termsCheckbox.check();
        }
        elements.click(checkoutButton);

        WaitUtils.waitForUrl(page, url -> url.contains("checkout") || url.contains("/login"), "checkout or login page");

        if (page.url().contains("/login") && guestCheckoutButton.count() > 0 && guestCheckoutButton.first().isVisible()) {
            elements.click(guestCheckoutButton.first());
            WaitUtils.waitForUrlContains(page, "/onepagecheckout");
        }

        // Checkout is ready when its first step is shown
        WaitUtils.waitForVisible(billingContinueBtn);
    }

    public void clickCheckoutWithoutTerms() {
        WaitUtils.waitForVisible(termsCheckbox);
        if (termsCheckbox.isChecked()) {
            termsCheckbox.uncheck();
        }
        WaitUtils.waitForVisible(checkoutButton);
        elements.click(checkoutButton);
    }

    public boolean isTermsWarningDisplayed() {
        return WaitUtils.isVisible(termsWarningBox);
    }

    public void completeAddressAndShippingSteps() {
        fillGuestBillingAddressIfNeeded();
        advanceStep(billingContinueBtn, "Billing");
        advanceStep(shippingAddressContinueBtn, "Shipping Address");
        advanceStep(shippingMethodContinueBtn, "Shipping Method");
    }

    public void completePaymentAndConfirm() {
        advanceStep(paymentMethodContinueBtn, "Payment Method");
        advanceStep(paymentInfoContinueBtn, "Payment Info");

        WaitUtils.waitForVisible(confirmOrderBtn);
        elements.click(confirmOrderBtn);
    }

    public String getOrderConfirmationMessage() {
        WaitUtils.waitForVisible(orderConfirmationHeading);
        return elements.getText(orderConfirmationHeading).trim();
    }

    private void fillGuestBillingAddressIfNeeded() {
        if (billingContinueBtn.isVisible()) {
            if (billingFirstName.isVisible() && billingFirstName.inputValue().isBlank()) {
                billingFirstName.fill("Test");
            }
            if (billingLastName.isVisible() && billingLastName.inputValue().isBlank()) {
                billingLastName.fill("User");
            }
            if (billingEmail.isVisible() && billingEmail.inputValue().isBlank()) {
                billingEmail.fill("test.checkout." + System.currentTimeMillis() + "@example.com");
            }
            if (billingCountry.isVisible()) {
                String currentCountry = billingCountry.inputValue();
                if (currentCountry == null || currentCountry.isBlank() || "0".equals(currentCountry)) {
                    billingCountry.selectOption("1"); // United States
                }
            }
            if (billingState.isVisible()) {
                page.waitForFunction(
                        "() => { const s = document.querySelector('#BillingNewAddress_StateProvinceId'); return !s || s.options.length <= 1 || s.value !== '0'; }"
                );
                if (billingState.locator("option").count() > 1 && "0".equals(billingState.inputValue())) {
                    billingState.selectOption(new com.microsoft.playwright.options.SelectOption().setIndex(1));
                }
            }
            if (billingCity.isVisible() && billingCity.inputValue().isBlank()) {
                billingCity.fill("Pune");
            }
            if (billingAddress1.isVisible() && billingAddress1.inputValue().isBlank()) {
                billingAddress1.fill("123 MG Road");
            }
            if (billingZip.isVisible() && billingZip.inputValue().isBlank()) {
                billingZip.fill("411001");
            }
            if (billingPhone.isVisible() && billingPhone.inputValue().isBlank()) {
                billingPhone.fill("9876543210");
            }
        }
    }

    private void advanceStep(Locator continueBtn, String stepName) {

        // The next step is loaded in the background, so wait for its button or for the last step
        Locator nextButton = WaitUtils.anyVisible(continueBtn, confirmOrderBtn);

        for (int attempt = 1; attempt <= 2 && WaitUtils.isVisible(nextButton); attempt++) {

            if (confirmOrderBtn.isVisible()) {
                return;
            }

            if (stepName.equals("Billing")) {
                fillGuestBillingAddressIfNeeded();
            }

            elements.click(continueBtn);

            if (WaitUtils.isHidden(continueBtn)) {
                return;
            }

            Log.info("Checkout step did not finish: " + stepName + " (try " + attempt + ")");
        }

        throw new FrameworkException("Checkout stopped at step: " + stepName
                + " | Validation errors: " + getValidationErrors());
    }

    private String getValidationErrors() {
        return page.locator("#opc-billing .field-validation-error, #opc-billing .validation-summary-errors")
                .allInnerTexts().toString();
    }
}
