package com.testDemoWebshop.driver;

import java.util.Arrays;

import com.microsoft.playwright.*;

/**
 * Created WebDriver instances based on browser configuration
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */


public class DriverFactory {

    public static Browser createDriver(String browserName,String headLess) {
  	    Playwright playwright = null;
    	try {
    	  playwright = Playwright.create();
          DriverManager.setPlaywright(playwright);

          Browser browser;

          boolean headless = Boolean.parseBoolean(headLess);

          // A headless browser has no screen to maximize on, so it gets a fixed size
          BrowserType.LaunchOptions options =
                  new BrowserType.LaunchOptions()
                          .setHeadless(headless)
                          .setArgs(Arrays.asList(headless ? "--window-size=1920,1080" : "--start-maximized"));

          switch (browserName.toLowerCase()) {

              case "chrome":
                  options.setChannel("chrome");
                  browser = playwright.chromium().launch(options);
                  break;

              case "edge":
                  options.setChannel("msedge");
                  browser = playwright.chromium().launch(options);
                  break;

              case "firefox":
                  browser = playwright.firefox().launch(options);
                  break;

              case "chromium":
                  browser = playwright.chromium().launch(options);
                  break;

              case "webkit":
                  browser = playwright.webkit().launch(options);
                  break;

              default:
                  throw new IllegalArgumentException(
                          "Unsupported browser: " + browserName);
          }

          return browser;
    	} catch (RuntimeException e) {

            if (playwright != null) {
                playwright.close();
            }

            DriverManager.unload();

            throw e;
        }
    	
      }
    public static void quitDriver() {

        try {

            if (DriverManager.getBrowserContext() != null) {
                DriverManager.getBrowserContext().close();
            }

            if (DriverManager.getBrowser() != null) {
                DriverManager.getBrowser().close();
            }

            if (DriverManager.getPlaywright() != null) {
                DriverManager.getPlaywright().close();
            }

        } finally {

            DriverManager.unload();
        }
    }
 
}