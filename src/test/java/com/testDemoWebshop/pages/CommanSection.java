package com.testDemoWebshop.pages;
/**
 * Object Repository - Cooman Header/ Footer Link Page
 * @author DivyanshGupta
 * @createdDate 22 Dec 2026
 * */
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.testDemoWebshop.base.BasePage;
import com.testDemoWebshop.utils.Log;
import com.testDemoWebshop.utils.WaitUtils;

public class CommanSection extends BasePage {
    Page page;

    private final Locator REGISTER_LINK;
    private final Locator LOGIN_LINK;
    private final Locator SHOPPING_CART_LINK;
    private final Locator WISHLIST_LINK;
    private final Locator SEARCH_TEXTBOX;
    private final Locator SEARCH_BUTTON;
    private final Locator BOOKS_MENU;
    private final Locator COMPUTERS_MENU;
    private final Locator ELECTRONICS_MENU;
    private final Locator APPAREL_MENU;
    private final Locator DIGITAL_DOWNLOADS_MENU;
    private final Locator JEWELRY_MENU;
    private final Locator GIFT_CARDS_MENU;

    // Added: Side Menu Locators
    private final Locator SIDE_CATEGORY_BLOCK;
    private final Locator SIDE_MANUFACTURER_BLOCK;
    private final Locator SIDE_NEWSLETTER_BLOCK;

    // Added: Footer Locators
    private final Locator FOOTER_INFORMATION_LINKS;
    private final Locator FOOTER_CUSTOMER_SERVICE_LINKS;
    private final Locator FOOTER_MY_ACCOUNT_LINKS;
    private final Locator FOOTER_FOLLOW_US_LINKS;

    public CommanSection(Page page) {
        super(page);
        this.page = page;

        REGISTER_LINK = page.locator("a.ico-register");
        LOGIN_LINK = page.locator("a.ico-login");
        SHOPPING_CART_LINK = page.locator(".header-links a.ico-cart");
        WISHLIST_LINK = page.locator(".header-links a.ico-wishlist");

        SEARCH_TEXTBOX = page.locator("#small-searchterms");
        SEARCH_BUTTON = page.locator("input.search-box-button");

        BOOKS_MENU = page.locator(".top-menu a[href='/books']");
        COMPUTERS_MENU = page.locator(".top-menu a[href='/computers']");
        ELECTRONICS_MENU = page.locator(".top-menu a[href='/electronics']");
        APPAREL_MENU = page.locator(".top-menu a[href='/apparel-shoes']");
        DIGITAL_DOWNLOADS_MENU = page.locator(".top-menu a[href='/digital-downloads']");
        JEWELRY_MENU = page.locator(".top-menu a[href='/jewelry']");
        GIFT_CARDS_MENU = page.locator(".top-menu a[href='/gift-cards']");

        // Added: Side Menu Locators
        SIDE_CATEGORY_BLOCK = page.locator(".side-2 .block-category-navigation");
        SIDE_MANUFACTURER_BLOCK = page.locator(".side-2 .block-manufacturer-navigation");
        SIDE_NEWSLETTER_BLOCK = page.locator(".side-2 .block-newsletter");

        // Added: Footer Locators
        FOOTER_INFORMATION_LINKS = page.locator(".footer-menu-wrapper .column.information ul li a");
        FOOTER_CUSTOMER_SERVICE_LINKS = page.locator(".footer-menu-wrapper .column.customer-service ul li a");
        FOOTER_MY_ACCOUNT_LINKS = page.locator(".footer-menu-wrapper .column.my-account ul li a");
        FOOTER_FOLLOW_US_LINKS = page.locator(".footer-menu-wrapper .column.follow-us ul li a");
    }

    // Navigation Methods

    public void clickRegister() {
        Log.info("Clicking Register Link");
        elements.click(REGISTER_LINK);
    }

    public void clickLogin() {
        Log.info("Clicking Login Link");
        elements.click(LOGIN_LINK);
    }

    public void clickShoppingCart() {
        Log.info("Clicking Shopping Cart");
        elements.click(SHOPPING_CART_LINK);
    }

    public void clickWishlist() {
        Log.info("Clicking Wishlist");
        elements.click(WISHLIST_LINK);
    }

    // Search Methods

    public void searchProduct(String productName) {
        Log.info("Searching Product: " + productName);
        elements.enterText(SEARCH_TEXTBOX, productName);
        elements.click(SEARCH_BUTTON);
    }

    public boolean isSearchBoxVisible() {
        return WaitUtils.isVisible(SEARCH_TEXTBOX) && WaitUtils.isVisible(SEARCH_BUTTON);
    }

    // Category Navigation

    public void clickBooks() {
        Log.info("Clicking Books Category");
        elements.click(BOOKS_MENU);
    }

    public void clickComputers() {
        Log.info("Clicking Computers Category");
        elements.click(COMPUTERS_MENU);
    }

    public void clickElectronics() {
        Log.info("Clicking Electronics Category");
        elements.click(ELECTRONICS_MENU);
    }

    public void clickApparelAndShoes() {
        Log.info("Clicking Apparel and Shoes Category");
        elements.click(APPAREL_MENU);
    }

    public void clickDigitalDownloads() {
        Log.info("Clicking Digital Downloads Category");
        elements.click(DIGITAL_DOWNLOADS_MENU);
    }

    public void clickJewelry() {
        Log.info("Clicking Jewelry Category");
        elements.click(JEWELRY_MENU);
    }

    public void clickGiftCards() {
        Log.info("Clicking Gift Cards Category");
        elements.click(GIFT_CARDS_MENU);
    }

    public boolean isHomePageDisplayed() {
        return WaitUtils.isVisible(page.locator(".topic-html-content-header")
                .getByText("Welcome to our store"));
    }

    // Added: Side Menu Methods

    public boolean isSideCategoryMenuVisible() {
        return WaitUtils.isVisible(SIDE_CATEGORY_BLOCK);
    }

    public boolean isSideManufacturerMenuVisible() {
        return WaitUtils.isVisible(SIDE_MANUFACTURER_BLOCK);
    }

    public boolean isSideNewsletterVisible() {
        return WaitUtils.isVisible(SIDE_NEWSLETTER_BLOCK);
    }

    public void clickSideCategory(String categoryName) {
        Log.info("Clicking Side Menu Category: " + categoryName);
        elements.click(SIDE_CATEGORY_BLOCK.locator(".listbox ul.list li a",
                new Locator.LocatorOptions().setHasText(categoryName)).first());
    }

    public void clickSideManufacturer(String manufacturerName) {
        Log.info("Clicking Side Menu Manufacturer: " + manufacturerName);
        elements.click(SIDE_MANUFACTURER_BLOCK.locator(".listbox ul.list li a",
                new Locator.LocatorOptions().setHasText(manufacturerName)).first());
    }

    // Added: Footer Methods

    public boolean areAllFooterColumnsVisible() {
        return WaitUtils.isVisible(FOOTER_INFORMATION_LINKS.first())
                && WaitUtils.isVisible(FOOTER_CUSTOMER_SERVICE_LINKS.first())
                && WaitUtils.isVisible(FOOTER_MY_ACCOUNT_LINKS.first())
                && WaitUtils.isVisible(FOOTER_FOLLOW_US_LINKS.first());
    }

    public void clickFooterLink(String linkText) {
        Log.info("Clicking Footer Link: " + linkText);
        elements.click(page.locator(".footer-menu-wrapper a",
                new Page.LocatorOptions().setHasText(linkText)).first());
    }
}
