
package com.testDemoWebshop.base;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.annotations.BeforeSuite;

import com.fasterxml.jackson.databind.JsonNode;
import com.microsoft.playwright.*;

import com.testDemoWebshop.config.ConfigReader;
import com.testDemoWebshop.pages.LoginPage;
import com.testDemoWebshop.utils.JsonReader;

public class AuthSetup {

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
                    page.navigate(ConfigReader.getProperty("loginUrl"));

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
                    page.waitForURL(
                            ConfigReader.getProperty("dashboard.url")
                    );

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
