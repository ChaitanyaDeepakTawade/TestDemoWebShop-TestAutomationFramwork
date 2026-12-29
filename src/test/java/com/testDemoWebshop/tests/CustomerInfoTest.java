package com.testDemoWebshop.tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.pages.CustomerInfoPage;
import com.testDemoWebshop.pages.RegisterPage;
import com.testDemoWebshop.model.Enumerations.*;
import com.testDemoWebshop.utils.AssertUtils;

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
        AssertUtils.assertEquals(customerInfo.getHeaderText().trim(), "My account - Customer info", "Customer info page header");
        AssertUtils.assertTrue(customerInfo.isMaleSelected(), "Male gender is selected");
        AssertUtils.assertEquals(customerInfo.getFirstName(), "Michael", "Registered first name");
        AssertUtils.assertEquals(customerInfo.getLastName(), "Johnson", "Registered last name");
        AssertUtils.assertEquals(customerInfo.getEmail(), email, "Registered email");
    }

    @Test(priority = 2)
    public void verifyCustomerInfoCanBeUpdated() {
        String newEmail = uniqueEmail();

        customerInfo.updateCustomerInfo("Female", "Emma", "Watson", newEmail);

        navigate(BASE_URL + "/customer/info");

        AssertUtils.assertTrue(customerInfo.isFemaleSelected(), "Female gender is selected after update");
        AssertUtils.assertEquals(customerInfo.getFirstName(), "Emma", "Updated first name");
        AssertUtils.assertEquals(customerInfo.getLastName(), "Watson", "Updated last name");
        AssertUtils.assertEquals(customerInfo.getEmail(), newEmail, "Updated email");
    }

    @Test(priority = 3)
    public void verifyFirstNameIsRequired() {
        customerInfo.enterFirstName("");
        customerInfo.clickSave();
        AssertUtils.assertEquals(customerInfo.getFirstNameError().trim(), "First name is required.", "First name required error");
    }

    @Test(priority = 4)
    public void verifyLastNameIsRequired() {
        customerInfo.enterLastName("");
        customerInfo.clickSave();
        AssertUtils.assertEquals(customerInfo.getLastNameError().trim(), "Last name is required.", "Last name required error");
    }

    @Test(priority = 5)
    public void verifyEmailIsRequired() {
        customerInfo.enterEmail("");
        customerInfo.clickSave();
        AssertUtils.assertEquals(customerInfo.getEmailError().trim(), "Email is required.", "Email required error");
    }

    @Test(priority = 6)
    public void verifyInvalidEmailIsRejected() {
        customerInfo.enterEmail("invalid-email");
        customerInfo.clickSave();
        AssertUtils.assertEquals(customerInfo.getEmailError().trim(), "Wrong email", "Invalid email error");
    }

    private String uniqueEmail() {
        return "qa" + System.nanoTime() + "@example.com";
    }
}