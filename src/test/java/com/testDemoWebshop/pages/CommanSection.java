package com.testDemoWebshop.pages;

import com.testDemoWebshop.base.BasePage;
import com.testDemoWebshop.utils.Log;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CommanSection extends BasePage{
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
		private final Locator LOGOUT;
	 
	public CommanSection(Page page) {
		super(page);
		// TODO Auto-generated constructor stub
   
        REGISTER_LINK = page.locator("a.ico-register");
        LOGIN_LINK = page.locator("a.ico-login");
        SHOPPING_CART_LINK = page.locator("a.ico-cart");
        WISHLIST_LINK = page.locator("a.ico-wishlist");

        SEARCH_TEXTBOX = page.locator("#small-searchterms");
        SEARCH_BUTTON = page.locator("input.search-box-button");
        
	    BOOKS_MENU = page.locator(".top-menu a[href='/books']");
		COMPUTERS_MENU = page.locator(".top-menu a[href='/computers']");
		ELECTRONICS_MENU = page.locator(".top-menu a[href='/electronics']");
		APPAREL_MENU = page.locator(".top-menu a[href='/apparel-shoes']");
		DIGITAL_DOWNLOADS_MENU = page.locator(".top-menu a[href='/digital-downloads']");
		JEWELRY_MENU = page.locator(".top-menu a[href='/jewelry']");
		GIFT_CARDS_MENU = page.locator(".top-menu a[href='/gift-cards']");
		LOGOUT = page.locator(".ico-logout");
		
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

            return page.locator(".topic-html-content-header")
                       .getByText("Welcome to our store")
                       .isVisible();
        }
        
        public void clickLogout() {

            Log.info("Clicking Logout Link");
            elements.click(LOGOUT);
        }
        
        public String currentPageUrl() {
        	Log.info("Checking Curent Page Url");
        	return page.url();
        	
        }

}

