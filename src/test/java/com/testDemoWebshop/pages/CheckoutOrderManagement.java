package com.testDemoWebshop.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.testDemoWebshop.base.BasePage;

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
        page.waitForFunction(
                "() => { const el = document.querySelector('#topcartlink .cart-qty'); return el && !el.textContent.includes('(0)'); }"
        );

        cartLink.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        cartLink.click();
        page.waitForURL("**/cart");
        cartFooter.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        cartTotals.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        checkoutButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }

    public void acceptTermsAndCheckout() {
        termsCheckbox.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        if (!termsCheckbox.isChecked()) {
            termsCheckbox.check();
        }
        checkoutButton.click();

        page.waitForURL(url -> url.contains("/onepagecheckout") || url.contains("/checkout") || url.contains("/login"));

        if (page.url().contains("/login") && guestCheckoutButton.count() > 0 && guestCheckoutButton.first().isVisible()) {
            guestCheckoutButton.first().click();
            page.waitForURL(url -> url.contains("/onepagecheckout") || url.contains("/checkout"));
        }
    }

    public void clickCheckoutWithoutTerms() {
        termsCheckbox.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        if (termsCheckbox.isChecked()) {
            termsCheckbox.uncheck();
        }
        checkoutButton.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        checkoutButton.click();
    }

    public boolean isTermsWarningDisplayed() {
        try {
            termsWarningBox.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE)
                    .setTimeout(10000));
            return termsWarningBox.isVisible();
        } catch (Exception e) {
            return false;
        }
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

        confirmOrderBtn.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(30000));
        confirmOrderBtn.click();
    }

    public String getOrderConfirmationMessage() {
        orderConfirmationHeading.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(30000));
        return orderConfirmationHeading.innerText().trim();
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
        long deadline = System.currentTimeMillis() + 25000;
        while (System.currentTimeMillis() < deadline) {
            if (confirmOrderBtn.isVisible()) {
                return;
            }
            if (continueBtn.isVisible()) {
                if (stepName.equals("Billing")) {
                    fillGuestBillingAddressIfNeeded();
                }
                continueBtn.click();
                try {
                    continueBtn.waitFor(new Locator.WaitForOptions()
                            .setState(WaitForSelectorState.HIDDEN)
                            .setTimeout(8000));
                    return;
                } catch (Exception ignored) {
                    // Retry if validation or AJAX step transition is still running
                }
            }
            page.waitForTimeout(400);
        }

        String validationErrors = "";
        try {
            validationErrors = page.locator("#opc-billing .field-validation-error, #opc-billing .validation-summary-errors")
                    .allInnerTexts().toString();
        } catch (Exception ignored) {
        }
        throw new IllegalStateException(
                "Timed out advancing one-page checkout step: " + stepName + " | errors: " + validationErrors
        );
    }
}