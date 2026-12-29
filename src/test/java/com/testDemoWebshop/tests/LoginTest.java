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
			logoutLink.waitFor();

			AssertUtils.assertTrue(logoutLink.isVisible(), "Valid user is logged in");

		} else {

			Locator error = page.locator(".validation-summary-errors");
			error.waitFor();

			AssertUtils.assertTrue(error.innerText().contains("Login was unsuccessful"),
					"Error is shown for invalid login");
		}
	}

}
