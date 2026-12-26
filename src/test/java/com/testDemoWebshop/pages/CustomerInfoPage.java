package com.testDemoWebshop.pages;

/**
 * Page Object - My account - Customer info
 */

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import com.testDemoWebshop.base.BasePage;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.utils.Log;

public class CustomerInfoPage extends BasePage {

    private final Locator HEADER_TEXT;
    private final Locator MALE_RADIO_BUTTON;
    private final Locator FEMALE_RADIO_BUTTON;
    private final Locator FIRST_NAME_TEXTBOX;
    private final Locator LAST_NAME_TEXTBOX;
    private final Locator EMAIL_TEXTBOX;
    private final Locator SAVE_BUTTON;
    private final Locator FIRST_NAME_ERROR;
    private final Locator LAST_NAME_ERROR;
    private final Locator EMAIL_ERROR;
    private final Locator ERROR_MESSAGE;

    public CustomerInfoPage(Page page) {

        super(page);

        HEADER_TEXT = page.locator(".page-title h1");
        MALE_RADIO_BUTTON = page.locator("#gender-male");
        FEMALE_RADIO_BUTTON = page.locator("#gender-female");
        FIRST_NAME_TEXTBOX = page.locator("#FirstName");
        LAST_NAME_TEXTBOX = page.locator("#LastName");
        EMAIL_TEXTBOX = page.locator("#Email");
        SAVE_BUTTON = page.locator("input[name='save-info-button']");
        FIRST_NAME_ERROR = page.locator("[data-valmsg-for='FirstName']");
        LAST_NAME_ERROR = page.locator("[data-valmsg-for='LastName']");
        EMAIL_ERROR = page.locator("[data-valmsg-for='Email']");
        ERROR_MESSAGE = page.locator(".message-error");
    }

    public String getHeaderText() {
        return elements.getText(HEADER_TEXT);
    }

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

    public void enterFirstName(String value) {
        Log.info("Entering First Name : " + value);
        elements.enterText(FIRST_NAME_TEXTBOX, value);
        DriverManager.getMyTestData().setFirst_Name(value);
    }

    public void enterLastName(String value) {
        Log.info("Entering Last Name : " + value);
        elements.enterText(LAST_NAME_TEXTBOX, value);
        DriverManager.getMyTestData().setLast_Name(value);
    }

    public void enterEmail(String value) {
        Log.info("Entering Email : " + value);
        elements.enterText(EMAIL_TEXTBOX, value);
        DriverManager.getMyTestData().setEmail(value);
    }

    public void clickSave() {
        Log.info("Clicking Save Button");
        elements.click(SAVE_BUTTON);
    }

    // Complete update
    public void updateCustomerInfo(String gender, String firstName,
                                   String lastName, String email) {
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
        clickSave();
    }

    public String getErrorMessage() {
        Log.info("Getting Customer Info Error Message");
        return elements.getText(ERROR_MESSAGE);
    }

    public String getFirstName() {
        return FIRST_NAME_TEXTBOX.inputValue();
    }

    public String getLastName() {
        return LAST_NAME_TEXTBOX.inputValue();
    }

    public String getEmail() {
        return EMAIL_TEXTBOX.inputValue();
    }

    public boolean isMaleSelected() {
        return MALE_RADIO_BUTTON.isChecked();
    }

    public boolean isFemaleSelected() {
        return FEMALE_RADIO_BUTTON.isChecked();
    }

    public String getFirstNameError() {
        return elements.getText(FIRST_NAME_ERROR);
    }

    public String getLastNameError() {
        return elements.getText(LAST_NAME_ERROR);
    }

    public String getEmailError() {
        return elements.getText(EMAIL_ERROR);
    }
}