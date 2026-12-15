package com.testDemoWebshop.pages;

/**
 * Page Object - Login Page
 *
 * @author ChaitanyaTawade
 * @createdDate 07 Dec 2026
 */

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

import com.testDemoWebshop.base.BasePage;
import com.testDemoWebshop.utils.Log;

public class LoginPage extends BasePage {

    private final Locator USERNAME_TEXTBOX;
    private final Locator PASSWORD_TEXTBOX;
    private final Locator LOGIN_BUTTON;

    public LoginPage(Page page) {

        super(page);
        USERNAME_TEXTBOX = page.locator("#Email");
        PASSWORD_TEXTBOX = page.locator("#Password");
        LOGIN_BUTTON = page.locator("input[type=\"submit\"][value=\"Log in\"]");
    }

    public void enterUsername(String value) {

        Log.info("Entering username - " + value);

        elements.enterText(USERNAME_TEXTBOX, value);
    }

    public void enterPassword(String value) {

        Log.info("Entering password - " + value);

        elements.enterText(PASSWORD_TEXTBOX, value);
    }

    public void clickLogin() {

        Log.info("Clicking Login Button");

        elements.click(LOGIN_BUTTON);
    }

    public void login(String user, String pass) {

        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }
}
