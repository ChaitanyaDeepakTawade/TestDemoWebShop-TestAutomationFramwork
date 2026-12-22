package com.testDemoWebshop.driver;
/**
 * Managed WebDriver instances
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 */

import com.microsoft.playwright.*;
import com.testDemoWebshop.model.*;

public class DriverManager {

    private static final ThreadLocal<Playwright> playwright =
            new ThreadLocal<>();

    private static final ThreadLocal<Browser> browser =
            new ThreadLocal<>();

    private static final ThreadLocal<BrowserContext> browserContext =
            new ThreadLocal<>();

    private static final ThreadLocal<Page> page =
            new ThreadLocal<>();

    private static final ThreadLocal<TestDataSet> myTestData =
            ThreadLocal.withInitial(TestDataSet::new);
    
    public static TestDataSet getMyTestData() {
        return myTestData.get();
    }

    public static void setMyTestData(TestDataSet data) {
        myTestData.set(data);
    }


	public static void setPlaywright(Playwright playwrightInstance) {
        playwright.set(playwrightInstance);
    }

    public static Playwright getPlaywright() {
        return playwright.get();
    }

    public static void setBrowser(Browser browserInstance) {
        browser.set(browserInstance);
    }

    public static Browser getBrowser() {
        return browser.get();
    }

    public static void setBrowserContext(BrowserContext context) {
        browserContext.set(context);
    }

    public static BrowserContext getBrowserContext() {
        return browserContext.get();
    }

    public static void setPage(Page pageInstance) {
        page.set(pageInstance);
    }

    public static Page getPage() {
        return page.get();
    }

    public static void unload() {
        page.remove();
        browserContext.remove();
        browser.remove();
        playwright.remove();
        myTestData.remove();

    }
}
