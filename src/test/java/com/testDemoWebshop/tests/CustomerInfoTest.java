package com.testDemoWebshop.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.pages.CustomerInfoPage;
import com.testDemoWebshop.pages.RegisterPage;
import com.testDemoWebshop.model.Enumerations.*;

public class CustomerInfoTest extends BaseTest {

    private static final String BASE_URL = "https://demowebshop.tricentis.com";

    private CustomerInfoPage customerInfo;
    private String email;

    // Start logged out; this test registers its own user
    @Override
    protected boolean requiresAuthentication() {
        return false;
    }

    // Skip BaseTest's first page load; we go straight to /register

    // Runs after BaseTest setup: registers a fresh user, then opens Customer info
    @BeforeMethod
    public void openCustomerInfo() {
        email = uniqueEmail();

        navigate(BASE_URL + "/register");
        RegisterPage register = new RegisterPage(page);
        register.register(Gender.MALE.displayName(), "Michael", "Johnson", email, "Test@12345", "Test@12345");
        register.clickContinueButton();

        navigate(BASE_URL + "/customer/info");
        customerInfo = new CustomerInfoPage(page);
    }

    @Test(priority = 1)
    public void verifyRegisteredDetailsAreDisplayed() {
        Assert.assertEquals(customerInfo.getHeaderText().trim(), "My account - Customer info");
        Assert.assertTrue(customerInfo.isMaleSelected());
        Assert.assertEquals(customerInfo.getFirstName(), "Michael");
        Assert.assertEquals(customerInfo.getLastName(), "Johnson");
        Assert.assertEquals(customerInfo.getEmail(), email);
    }

    @Test(priority = 2)
    public void verifyCustomerInfoCanBeUpdated() {
        String newEmail = uniqueEmail();

        customerInfo.updateCustomerInfo("Female", "Emma", "Watson", newEmail);

        navigate(BASE_URL + "/customer/info");

        Assert.assertTrue(customerInfo.isFemaleSelected());
        Assert.assertEquals(customerInfo.getFirstName(), "Emma");
        Assert.assertEquals(customerInfo.getLastName(), "Watson");
        Assert.assertEquals(customerInfo.getEmail(), newEmail);
    }

    @Test(priority = 3)
    public void verifyFirstNameIsRequired() {
        customerInfo.enterFirstName("");
        customerInfo.clickSave();
        Assert.assertEquals(customerInfo.getFirstNameError().trim(), "First name is required.");
    }

    @Test(priority = 4)
    public void verifyLastNameIsRequired() {
        customerInfo.enterLastName("");
        customerInfo.clickSave();
        Assert.assertEquals(customerInfo.getLastNameError().trim(), "Last name is required.");
    }

    @Test(priority = 5)
    public void verifyEmailIsRequired() {
        customerInfo.enterEmail("");
        customerInfo.clickSave();
        Assert.assertEquals(customerInfo.getEmailError().trim(), "Email is required.");
    }

    @Test(priority = 6)
    public void verifyInvalidEmailIsRejected() {
        customerInfo.enterEmail("invalid-email");
        customerInfo.clickSave();
        Assert.assertEquals(customerInfo.getEmailError().trim(), "Wrong email");
    }

    private String uniqueEmail() {
        return "qa" + System.nanoTime() + "@example.com";
    }
}