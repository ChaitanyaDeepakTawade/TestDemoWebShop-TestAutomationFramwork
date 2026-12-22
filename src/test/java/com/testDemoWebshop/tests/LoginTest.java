package com.testDemoWebshop.tests;

/**
 * Transactional Test Scripts - Login Page
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */
import org.testng.Assert;
import org.testng.annotations.Test;

import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.dataProvider.*;

public class LoginTest extends BaseTest {
	@Override
	protected boolean requiresAuthentication() {
		return false;
	}

	@Test(dataProvider = "loginData", dataProviderClass = TestDataProvider.class)
	public void verifyLogin(String username, String password) {

		pages.commanSection.clickLogin();
		pages.login.login(username, password);

	}

}
