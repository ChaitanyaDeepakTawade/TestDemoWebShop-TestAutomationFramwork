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
import com.microsoft.playwright.Page;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.pages.CataloguePage;
import com.testDemoWebshop.pages.CheckoutOrderManagement;
import com.testDemoWebshop.pages.CommanSection;
import com.testDemoWebshop.pages.LoginPage;
import com.testDemoWebshop.pages.RegisterPage;
import com.testDemoWebshop.pages.ShoppingCartPage;

public class PageManager {

    public final CommanSection commanSection;
    public final LoginPage login;
    public final RegisterPage registerPage;
    public final ShoppingCartPage shoppingCartPage;
    public final CheckoutOrderManagement checkoutOrderManagement;
    public final CataloguePage cataloguePage;

    public PageManager() {
        Page page = DriverManager.getPage();
        this.commanSection = new CommanSection(page);
        this.login = new LoginPage(page);
        this.registerPage = new RegisterPage(page);
        this.shoppingCartPage = new ShoppingCartPage(page);
        this.checkoutOrderManagement = new CheckoutOrderManagement(page);
        this.cataloguePage = new CataloguePage(page);
    }
}