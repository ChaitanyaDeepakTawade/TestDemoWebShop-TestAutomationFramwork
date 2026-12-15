package com.testDemoWebshop.base;

/**
 * Page Object Manager
 *
 * Responsible for initializing and providing centralized access to
 * all Page Objects using a single Playwright Page instance.
 *
 * Avoids repeated Page Object creation in test classes and improves
 * code reusability, maintainability, and test readability.
 *
 * Each test execution maintains its own Page Object Manager instance
 * to ensure test isolation and support parallel execution.
 *
 * @author ChaitanyaTawade
 * @createdDate 13 Dec 2026
 */
import com.testDemoWebshop.pages.*;
import com.microsoft.playwright.Page;

public class PageManager {
	
	public final LoginPage login;
	public final CommanSection commanSection;

    public PageManager(Page page) {

        login = new LoginPage(page);
        commanSection = new CommanSection(page);
  }
}
