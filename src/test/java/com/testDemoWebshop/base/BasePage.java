package com.testDemoWebshop.base;
/**
 * Provided common WebDriver functionality to Page Objects
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */

import com.testDemoWebshop.elements.*;
import com.microsoft.playwright.Page;

public class BasePage {

	    protected Page page;

	    protected Elements elements;

	    public BasePage(Page page) {

	        this.page = page;

	        this.elements = new Elements(page);
	    }

	    public String getPageTitle() {

	        return page.title();
	    }

	    public String getCurrentUrl() {

	        return page.url();
	    }
}