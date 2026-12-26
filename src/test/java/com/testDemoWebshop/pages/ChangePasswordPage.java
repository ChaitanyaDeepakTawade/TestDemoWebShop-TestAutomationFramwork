package com.testDemoWebshop.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.testDemoWebshop.base.BasePage;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.utils.Log;



/**
 * Page Object - My Account : Change Password Page
 *
 * @author ChaitanyaTawade
 * @createdDate 23 Dec 2026
 */


    public class ChangePasswordPage extends BasePage {

        // Locators
        private final Locator HEADER_TEXT;
        private final Locator OLD_PASSWORD_TEXTBOX;
        private final Locator NEW_PASSWORD_TEXTBOX;
        private final Locator CONFIRM_NEW_PASSWORD_TEXTBOX;
        private final Locator CHANGE_PASSWORD_BUTTON;

        private final Locator ERROR_SUMMARY_MESSAGE;
        private final Locator OLD_PASSWORD_ERROR_MESSAGE;
        private final Locator NEW_PASSWORD_ERROR_MESSAGE;
        private final Locator CONFIRM_NEW_PASSWORD_ERROR_MESSAGE;
        private final Locator SUCCESS_MESSAGE;

        public ChangePasswordPage(Page page) {

            super(page);

            HEADER_TEXT = page.locator(".page-title");

            OLD_PASSWORD_TEXTBOX = page.locator("#OldPassword");
            NEW_PASSWORD_TEXTBOX = page.locator("#NewPassword");
            CONFIRM_NEW_PASSWORD_TEXTBOX = page.locator("#ConfirmNewPassword");

            CHANGE_PASSWORD_BUTTON = page.locator(".change-password-button");

            ERROR_SUMMARY_MESSAGE = page.locator(".message-error");
            OLD_PASSWORD_ERROR_MESSAGE = page.locator("[data-valmsg-for='OldPassword']");
            NEW_PASSWORD_ERROR_MESSAGE = page.locator("[data-valmsg-for='NewPassword']");
            CONFIRM_NEW_PASSWORD_ERROR_MESSAGE = page.locator("[data-valmsg-for='ConfirmNewPassword']");

            // Not in the shared HTML: confirm after a successful password change
            SUCCESS_MESSAGE = page.locator(".result");
        }

        // Page Header
        public String getHeaderText() {

            Log.info("Getting Change Password Page Header");
            return elements.getText(HEADER_TEXT);
        }

        // Password Details
        public void enterOldPassword(String value) {

            Log.info("Entering Old Password");
            elements.enterText(OLD_PASSWORD_TEXTBOX, value);
        }

        public void enterNewPassword(String value) {

            Log.info("Entering New Password");
            elements.enterText(NEW_PASSWORD_TEXTBOX, value);
        }

        public void enterConfirmNewPassword(String value) {

            Log.info("Entering Confirm New Password");
            elements.enterText(CONFIRM_NEW_PASSWORD_TEXTBOX, value);
        }

        // Change Password Action
        public void clickChangePassword() {

            Log.info("Clicking Change Password Button");
            elements.click(CHANGE_PASSWORD_BUTTON);
        }

        // Complete Password Change
        public void changePassword(String oldPassword, String newPassword,
                                   String confirmNewPassword) {

            enterOldPassword(oldPassword);
            enterNewPassword(newPassword);
            enterConfirmNewPassword(confirmNewPassword);

            clickChangePassword();
        }

        // Call only after the success message is verified
        public void saveNewPasswordToTestData(String newPassword) {

            DriverManager.getMyTestData().setPassword(newPassword);
        }

        // Success and Error Messages
        public String getSuccessMessage() {

            Log.info("Getting Password Change Success Message");
            return elements.getText(SUCCESS_MESSAGE);
        }

        public String getErrorSummaryMessage() {

            Log.info("Getting Error Summary Message");
            return elements.getText(ERROR_SUMMARY_MESSAGE);
        }

        public String getOldPasswordErrorMessage() {

            Log.info("Getting Old Password Error Message");
            return elements.getText(OLD_PASSWORD_ERROR_MESSAGE);
        }

        public String getNewPasswordErrorMessage() {

            Log.info("Getting New Password Error Message");
            return elements.getText(NEW_PASSWORD_ERROR_MESSAGE);
        }

        public String getConfirmNewPasswordErrorMessage() {

            Log.info("Getting Confirm New Password Error Message");
            return elements.getText(CONFIRM_NEW_PASSWORD_ERROR_MESSAGE);
        }
    }


