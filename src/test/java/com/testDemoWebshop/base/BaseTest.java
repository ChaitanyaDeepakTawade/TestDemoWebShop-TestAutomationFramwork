
package com.testDemoWebshop.base;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.testDemoWebshop.config.ConfigReader;
import com.testDemoWebshop.driver.DriverFactory;
import com.testDemoWebshop.driver.DriverManager;
import com.testDemoWebshop.pages.RegisterPage;
import com.testDemoWebshop.reports.ReportManager;
import com.testDemoWebshop.utils.RandomDataCreator;
import com.testDemoWebshop.utils.WaitUtils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Tracing;

/**
 * Centralized browser setup and teardown.
 *
 * @author ChaitanyaTawade
 * @createdDate 07 Dec 2026
 */

public class BaseTest extends AuthSetup {

	protected Page page;
	protected PageManager pages;
	protected BrowserContext context;

	private static final Logger log = LogManager.getLogger(BaseTest.class);

	// Browser of the current test, from testng.xml or config.properties
	private String browserName;

	// Saved login of each test class and browser that uses its own user (created once per run)
	private static final Map<String, Path> CLASS_USER_AUTH = new ConcurrentHashMap<>();
	
	protected boolean requiresAuthentication() {
	    return true;
	}

	/**
	 * Return true in test classes that change account data (cart, wishlist, orders).
	 * The class then gets its own new user, so parallel classes do not affect each other.
	 */
	protected boolean usesOwnUser() {
	    return false;
	}

	protected void navigate(String url) {
	    openPage(page, url);
	}
	
	/**
	 * Browser comes from the "browser" parameter in testng.xml. When a single class is
	 * run without testng.xml, the browser in config.properties is used.
	 */
	@Parameters("browser")
	@BeforeMethod
	public void setUp(@Optional("") String browser) {

		log.info("========== Test Execution Started ==========");

		try {

			// Initialize Browser
			browserName = browser.isBlank() ? ConfigReader.getProperty("browser") : browser;
			String headLessMode = ConfigReader.getProperty("headless");

			DriverManager.setBrowser(DriverFactory.createDriver(browserName, headLessMode));

			// Create BrowserContext options
			Browser.NewContextOptions contextOptions =
			        new Browser.NewContextOptions()
			                .setViewportSize(null);

			// Load saved authentication state
			if (requiresAuthentication()) {

			    Path authPath = usesOwnUser()
			            ? getClassUserAuth()
			            : Paths.get("playwright", ".auth", "user.json");

			    if (!Files.exists(authPath)) {
			        throw new IllegalStateException(
			                "Authentication state not found: " + authPath
			        );
			    }

			    contextOptions.setStorageStatePath(authPath);

			    log.info("Saved authentication state loaded");

			} else {

			    log.info("Fresh unauthenticated browser context created");
			}

			// Create BrowserContext
			context = DriverManager.getBrowser().newContext(contextOptions);

			context.setDefaultNavigationTimeout(WaitUtils.pageLoadTimeout());

			DriverManager.setBrowserContext(context);
			
			// Start Playwright Tracing
			context.tracing()
					.start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));

			// Create Page
			page = context.newPage();

			DriverManager.setPage(page);

			// Navigate based on authentication requirement
			String applicationUrl;

			if (requiresAuthentication()) {

				applicationUrl = ConfigReader.getProperty("url");

			} else {

				applicationUrl = ConfigReader.getProperty("url")+"login";

			}

			openPage(page, applicationUrl);

			// Initialize Page Manager
			pages = new PageManager();

			DriverManager.getMyTestData().setBaseUrl(ConfigReader.getProperty("url"));
			
			log.info("Browser initialized successfully: {}", browserName);

		} catch (Exception e) {

			log.error("Failed to initialize browser", e);

			// The browser is closed here, so tearDown must not use this context again
			context = null;
			page = null;

			DriverFactory.quitDriver();

			throw e;
		}
	}

	/** Registers a new user on first use in a test class and browser and returns its saved login. */
	private Path getClassUserAuth() {

		String userKey = getClass().getSimpleName() + "_" + browserName;

		Path savedAuth = CLASS_USER_AUTH.get(userKey);

		if (savedAuth != null) {
			return savedAuth;
		}

		Path authPath = Paths.get("playwright", ".auth", userKey + ".json");

		String email = "auto" + System.nanoTime() + RandomDataCreator.getNumber(4) + "@example.com";
		String password = RandomDataCreator.getPassword(8);

		try (BrowserContext registerContext = DriverManager.getBrowser().newContext()) {

			Page registrationPage = registerContext.newPage();
			openPage(registrationPage, ConfigReader.getProperty("url") + "register");

			RegisterPage registerPage = new RegisterPage(registrationPage);
			registerPage.register("Male", "Auto", "User", email, password, password);

			String message = registerPage.getRegistrationSuccessMessage();

			if (!message.contains("Your registration completed")) {
				throw new IllegalStateException("User registration failed: " + message);
			}

			// Registration also logs the user in, so this saves a logged-in state
			registerContext.storageState(new BrowserContext.StorageStateOptions().setPath(authPath));
		}

		CLASS_USER_AUTH.put(userKey, authPath);
		log.info("New user registered for {}: {}", userKey, email);

		return authPath;
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown(ITestResult result) {

		log.info("Closing browser");

		String testName = result.getMethod().getMethodName();

		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

		try {

			if (context != null) {

				// Create Trace Folder
				Path traceFolder = Paths.get(ReportManager.getExecutionFolder(), "Traces");

				Files.createDirectories(traceFolder);

				// Generate Unique Trace File
				Path tracePath = traceFolder.resolve(testName + "_" + browserName + "_" + timestamp + "_trace.zip");

				// Stop Tracing and Save ZIP
				context.tracing().stop(new Tracing.StopOptions().setPath(tracePath));

				log.info("Playwright trace saved: {}", tracePath);
			}

		} catch (Exception e) {

			// A missing trace must not fail or skip any test
			log.warn("Playwright trace was not saved: {}", e.getMessage());

		} finally {

			// Always Close Browser
			try {
				DriverFactory.quitDriver();
			} finally {

				page = null;
				pages = null;
				context = null;

				log.info("========== Test Execution Completed ==========");
			}
		}
	}
}
