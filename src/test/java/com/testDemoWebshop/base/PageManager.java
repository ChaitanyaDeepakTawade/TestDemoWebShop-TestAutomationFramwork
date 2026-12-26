package com.testDemoWebshop.base;

import com.microsoft.playwright.Page;
import com.testDemoWebshop.driver.DriverManager;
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

    public PageManager() {
        Page page = DriverManager.getPage();
        this.commanSection = new CommanSection(page);
        this.login = new LoginPage(page);
        this.registerPage = new RegisterPage(page);
        this.shoppingCartPage = new ShoppingCartPage(page);
        this.checkoutOrderManagement = new CheckoutOrderManagement(page);
    }
}