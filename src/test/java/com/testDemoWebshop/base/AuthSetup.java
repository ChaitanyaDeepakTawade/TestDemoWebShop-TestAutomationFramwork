
package com.testDemoWebshop.base;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeSuite;

import com.fasterxml.jackson.databind.JsonNode;
import com.microsoft.playwright.*;

import com.testDemoWebshop.config.ConfigReader;
import com.testDemoWebshop.exceptions.FrameworkException;
import com.testDemoWebshop.pages.LoginPage;
import com.testDemoWebshop.utils.JsonReader;

public class AuthSetup {

    private static final Logger log = LogManager.getLogger(AuthSetup.class);

    /** Opens a page. If the site is slow or the connection drops, it tries one more time. */
    protected static void openPage(Page page, String url) {

        try {
            page.navigate(url);

        } catch (PlaywrightException firstError) {
            log.warn("Page did not open, trying again: {}", url);

            try {
                page.navigate(url);

            } catch (PlaywrightException secondError) {
                throw new FrameworkException("Page did not open after 2 tries: " + url, secondError);
            }
        }
    }

    @BeforeSuite(alwaysRun = true)
    public void setupAuthentication() throws Exception {

        Path authPath = Paths.get(
                "playwright", ".auth", "user.json"
        );

        Files.createDirectories(authPath.getParent());

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(true)
            );

            try {

                BrowserContext context = browser.newContext();

                try {

                    Page page = context.newPage();

                    // Navigate to login page
                    openPage(page, ConfigReader.getProperty("loginUrl"));

                    // Read login credentials
                    JsonNode data = JsonReader.readJson("loginData.json");

                    String username = data.get("validUser")
                            .get("username").asText();

                    String password = data.get("validUser")
                            .get("password").asText();

                    // Perform login
                    LoginPage loginPage = new LoginPage(page);

                    loginPage.login(username, password);

                    // Verify successful login
                    try {
                        page.waitForURL(ConfigReader.getProperty("dashboard.url"));

                    } catch (TimeoutError e) {
                        throw new FrameworkException("Login failed for user " + username
                                + ". Check validUser in loginData.json", e);
                    }

                    // Save authentication state
                    context.storageState(
                            new BrowserContext.StorageStateOptions()
                                    .setPath(authPath)
                    );

                } finally {
                    context.close();
                }

            } finally {
                browser.close();
            }
        }
    }
}
