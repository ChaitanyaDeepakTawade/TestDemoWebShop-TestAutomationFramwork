package com.testDemoWebshop.tests;

import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.pages.ChangePasswordPage;
import com.testDemoWebshop.pages.RegisterPage;
import com.testDemoWebshop.utils.AssertUtils;
import com.testDemoWebshop.utils.WaitUtils;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


/**
 * Test Class - My Account : Change Password
 *
 * @author ChaitanyaTawade
 * @createdDate 23 Dec 2026
 */

public class ChangePasswordTest extends BaseTest {

        private static final String BASE_URL = "https://demowebshop.tricentis.com";
        private static final String OLD_PASSWORD = "Test@12345";
        private static final String NEW_PASSWORD = "NewPass@12345";

        private ChangePasswordPage changePasswordPage;
        private String registeredEmail;

        @Override
        protected boolean requiresAuthentication() {
            return false;
        }



        // Each test gets a new, logged-in user
        @BeforeMethod
        public void registerUserAndOpenChangePassword() {

            registeredEmail = "auto" + System.currentTimeMillis() + "@example.com";

            navigate(BASE_URL + "/register");

            RegisterPage registerPage = new RegisterPage(page);
            registerPage.register("Male", "Michael", "Johnson",
                    registeredEmail, OLD_PASSWORD, OLD_PASSWORD);

            AssertUtils.assertTrue(registerPage.getRegistrationSuccessMessage()
                    .contains("Your registration completed"), "New user registration is completed");

            navigate(BASE_URL + "/customer/changepassword");
            changePasswordPage = new ChangePasswordPage(page);
        }

        @Test(priority = 1)
        public void verifyPasswordCanBeChanged() {

            AssertUtils.assertTrue(changePasswordPage.getHeaderText()
                    .contains("My account - Change password"), "Change password page is open");

            changePasswordPage.changePassword(OLD_PASSWORD, NEW_PASSWORD, NEW_PASSWORD);

            AssertUtils.assertTrue(changePasswordPage.getSuccessMessage()
                    .contains("Password was changed"), "Password change success message is shown");
            changePasswordPage.saveNewPasswordToTestData(NEW_PASSWORD);

            // Confirm the new password works
            navigate(BASE_URL + "/logout");
            navigate(BASE_URL + "/login");
            page.locator("#Email").fill(registeredEmail);
            page.locator("#Password").fill(NEW_PASSWORD);
            page.locator("input.login-button").click();

            AssertUtils.assertTrue(WaitUtils.isVisible(page.locator(".header-links a[href='/logout']")),
                    "User can log in with the new password");
        }

        @Test(priority = 2)
        public void verifyWrongOldPasswordIsRejected() {

            changePasswordPage.changePassword("Wrong@12345", NEW_PASSWORD, NEW_PASSWORD);

            AssertUtils.assertTrue(changePasswordPage.getErrorSummaryMessage()
                    .contains("Old password doesn't match"), "Wrong old password error is shown");
        }

        @Test(priority = 3)
        public void verifyMandatoryFieldErrors() {

            changePasswordPage.clickChangePassword();

            AssertUtils.assertEquals(changePasswordPage.getOldPasswordErrorMessage().trim(),
                    "Old password is required.", "Old password required error");
            AssertUtils.assertEquals(changePasswordPage.getNewPasswordErrorMessage().trim(),
                    "New password is required.", "New password required error");
            AssertUtils.assertEquals(changePasswordPage.getConfirmNewPasswordErrorMessage().trim(),
                    "Password is required.", "Confirm password required error");
        }

        @Test(priority = 4)
        public void verifyShortPasswordIsRejected() {

            changePasswordPage.changePassword(OLD_PASSWORD, "12345", "12345");

            AssertUtils.assertEquals(changePasswordPage.getNewPasswordErrorMessage().trim(),
                    "The password should have at least 6 characters.", "Short password error");
        }

        @Test(priority = 5)
        public void verifyPasswordMismatchIsRejected() {

            changePasswordPage.changePassword(OLD_PASSWORD, NEW_PASSWORD, "Other@12345");

            AssertUtils.assertEquals(changePasswordPage.getConfirmNewPasswordErrorMessage().trim(),
                    "The new password and confirmation password do not match.", "Password mismatch error");
        }
    }


