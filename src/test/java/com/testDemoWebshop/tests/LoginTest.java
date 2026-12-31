package com.testDemoWebshop.tests;

/**
 * Transactional Test Scripts - Login Page
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;

import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.dataProvider.*;
import com.testDemoWebshop.utils.AssertUtils;
import com.testDemoWebshop.utils.WaitUtils;

public class LoginTest extends BaseTest {
	@Override
	protected boolean requiresAuthentication() {
		return false;
	}

	@Test(dataProvider = "loginData", dataProviderClass = TestDataProvider.class)
	public void verifyLogin(String username, String password, boolean shouldLogin) {

		pages.commanSection.clickLogin();
		pages.login.login(username, password);

		if (shouldLogin) {

			Locator logoutLink = page.locator(".header-links a[href='/logout']");

			AssertUtils.assertTrue(WaitUtils.isVisible(logoutLink), "Valid user is logged in");

		} else {

			Locator error = page.locator(".validation-summary-errors");
			WaitUtils.waitForVisible(error);

			AssertUtils.assertTrue(error.innerText().contains("Login was unsuccessful"),
					"Error is shown for invalid login");
		}
	}

}
