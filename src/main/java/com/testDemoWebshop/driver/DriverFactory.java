package com.testDemoWebshop.driver;

import java.util.Arrays;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.microsoft.playwright.*;
import com.testDemoWebshop.exceptions.FrameworkException;

/**
 * Created WebDriver instances based on browser configuration
 * @author ChaitanyaTawade 
 * @createdDate 07 Dec 2026
 * */


public class DriverFactory {

    private static final Logger log = LogManager.getLogger(DriverFactory.class);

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

            throw new FrameworkException("Could not start browser '" + browserName
                    + "' (headless=" + headLess + "). Check that it is installed and that"
                    + " this Windows account is allowed to open it.", e);
        }
    	
      }
    public static void quitDriver() {

        try {

            close("browser context", DriverManager.getBrowserContext());
            close("browser", DriverManager.getBrowser());
            close("Playwright", DriverManager.getPlaywright());

        } finally {

            DriverManager.unload();
        }
    }

    // One failed close must not keep the others open or hide the real test error
    private static void close(String name, AutoCloseable resource) {

        if (resource == null) {
            return;
        }

        try {
            resource.close();
        } catch (Exception e) {
            log.warn("Could not close {}: {}", name, e.getMessage());
        }
    }
 
}