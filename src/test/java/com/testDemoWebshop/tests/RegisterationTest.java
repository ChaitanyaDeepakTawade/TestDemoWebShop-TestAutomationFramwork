package com.testDemoWebshop.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.model.Enumerations.*;
import com.testDemoWebshop.utils.AssertUtils;
import com.testDemoWebshop.utils.RandomDataCreator;

public class RegisterationTest extends BaseTest {
	@Override
	protected boolean requiresAuthentication() {
		return false;
	}

	@Test
	void verifyUserIsAbleToRegisterSucussfully() {

		pages.commanSection.clickRegister();

		AssertUtils.assertEquals(pages.commanSection.getCurrentUrl(),DriverManager.getMyTestData().getBaseUrl() + "register", "Verification of Registation Page is Open");
		
		String password = RandomDataCreator.getPassword(8);
		pages.registerPage.register(Gender.MALE.displayName(), RandomDataCreator.getRandomFirstName(),
				RandomDataCreator.getRandomLastName(), RandomDataCreator.getMailId("pmail.com"),
				password,password);
		
		AssertUtils.assertEquals(pages.registerPage.getRegistrationSuccessMessage(),SuccessMessage.REGISTRATION_SUCCESS_MSG.displayName(),"Registration success message validation");
		
		pages.registerPage.clickContinueButton();
		
		AssertUtils.assertEquals(pages.commanSection.getCurrentUrl(),DriverManager.getMyTestData().getBaseUrl(),"Verifing Home page open" );
	}

}
