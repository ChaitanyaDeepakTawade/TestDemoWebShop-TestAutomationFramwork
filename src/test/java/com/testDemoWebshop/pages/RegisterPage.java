
package com.testDemoWebshop.pages;

/**
 * Page Object - Register Page
 *
 * @author ChaitanyaTawade
 * @createdDate 22 Dec 2026
 */

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.Locator;

import com.testDemoWebshop.base.BasePage;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.utils.Log;

public class RegisterPage extends BasePage {

    // Locators
	private final Locator HEADER_TEXT;
    private final Locator MALE_RADIO_BUTTON;
    private final Locator FEMALE_RADIO_BUTTON;
    private final Locator FIRST_NAME_TEXTBOX;
    private final Locator LAST_NAME_TEXTBOX;
    private final Locator EMAIL_TEXTBOX;
    private final Locator PASSWORD_TEXTBOX;
    private final Locator CONFIRM_PASSWORD_TEXTBOX;
    private final Locator REGISTER_BUTTON;
    private final Locator REGISTRATION_ERROR_MESSAGE;
    
    private final Locator REGISTRATION_SUCCESS_MESSAGE;
    private final Locator CONTINUE_BUTTON;
    
    public RegisterPage(Page page) {

        super(page);

        HEADER_TEXT=page.locator(".page-title");
        		
        MALE_RADIO_BUTTON = page.locator("#gender-male");
        FEMALE_RADIO_BUTTON = page.locator("#gender-female");

        FIRST_NAME_TEXTBOX = page.locator("#FirstName");
        LAST_NAME_TEXTBOX = page.locator("#LastName");
        EMAIL_TEXTBOX = page.locator("#Email");
        PASSWORD_TEXTBOX = page.locator("#Password");
        CONFIRM_PASSWORD_TEXTBOX = page.locator("#ConfirmPassword");

        REGISTER_BUTTON = page.locator("#register-button");

        REGISTRATION_ERROR_MESSAGE = page.locator(".message-error");
        REGISTRATION_SUCCESS_MESSAGE = page.locator(".result");
        CONTINUE_BUTTON = page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Continue"));
        
    }

    // Gender Selection
    public void selectMale() {

        Log.info("Selecting Male Gender");
        elements.click(MALE_RADIO_BUTTON);
        DriverManager.getMyTestData().setGender("Male");
    }

    public void selectFemale() {

        Log.info("Selecting Female Gender");
        elements.click(FEMALE_RADIO_BUTTON);
        DriverManager.getMyTestData().setGender("Female");
    }

    // Personal Details
    public void enterFirstName(String value) {

        Log.info("Entering First Name : "+value);
        elements.enterText(FIRST_NAME_TEXTBOX, value);
        DriverManager.getMyTestData().setFirst_Name(value);
    }

    public void enterLastName(String value) {

        Log.info("Entering Last Name : "+value);
        elements.enterText(LAST_NAME_TEXTBOX, value);
        DriverManager.getMyTestData().setLast_Name(value);
    }

    public void enterEmail(String value) {

        Log.info("Entering Email : "+value);
        elements.enterText(EMAIL_TEXTBOX, value);
        DriverManager.getMyTestData().setEmail(value);
    }

    // Password Details
    public void enterPassword(String value) {

        Log.info("Entering Password : "+value);
        elements.enterText(PASSWORD_TEXTBOX, value);
        DriverManager.getMyTestData().setPassword(value);
    }

    public void enterConfirmPassword(String value) {

        Log.info("Entering Confirm Password : "+value);
        elements.enterText(CONFIRM_PASSWORD_TEXTBOX, value);
    }

    // Register Action
    public void clickRegister() {

        Log.info("Clicking Register Button");
        elements.click(REGISTER_BUTTON);
    }

    // Complete Registration
    public void register(String gender, String firstName,
                         String lastName, String email,
                         String password, String confirmPassword) {

        if (gender.equalsIgnoreCase("Male")) {
            selectMale();
        } else if (gender.equalsIgnoreCase("Female")) {
            selectFemale();
        } else {
            throw new IllegalArgumentException("Invalid gender: " + gender);
        }

        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPassword(password);
        enterConfirmPassword(confirmPassword);

        clickRegister();
    }

    // Registration Error Message
    public String getRegistrationErrorMessage() {

        Log.info("Getting Registration Error Message");
        return elements.getText(REGISTRATION_ERROR_MESSAGE);
    }
    
    public String getRegistrationSuccessMessage() {

        Log.info("Getting Registration Success Message");
        return elements.getText(REGISTRATION_SUCCESS_MESSAGE);
    }
    
    public void clickContinueButton() {

        Log.info("Clicking Continue Button");
        elements.click(CONTINUE_BUTTON);
    }
}
