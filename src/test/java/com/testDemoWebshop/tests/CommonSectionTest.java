package com.testDemoWebshop.tests;
/**
 * Transactional Test Scripts - Cooman HEader Footer Link Page
 * @author DivyanshGupta
 * @createdDate 22 Dec 2026
 * */
import com.microsoft.playwright.Locator;
import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.pages.CommanSection;
import com.testDemoWebshop.utils.AssertUtils;
import org.testng.annotations.Test;

public class CommonSectionTest extends BaseTest {

    // 1. Product Search: Valid product
    @Test(priority = 1)
    public void verifyValidProductSearch() {
        CommanSection commanSection = new CommanSection(page);
        AssertUtils.assertTrue(commanSection.isSearchBoxVisible(), "Search box should be visible");

        commanSection.searchProduct("Book");
        AssertUtils.assertTrue(page.url().contains("/search"), "Search results page is open");
        page.locator(".product-item").first().waitFor();
        AssertUtils.assertTrue(page.locator(".product-item").count() > 0, "Search results are shown for 'Book'");
    }

    // 2. Product Search: Invalid product (no results)
    @Test(priority = 2)
    public void verifyInvalidProductSearchShowsNoResults() {
        CommanSection commanSection = new CommanSection(page);

        commanSection.searchProduct("xyznonexistentproduct999");
        AssertUtils.assertTrue(page.url().contains("/search"), "Search results page is open");
        Locator noResultsMessage = page.locator(".search-results").getByText("No products were found");
        noResultsMessage.waitFor();
        AssertUtils.assertTrue(noResultsMessage.isVisible(),
                "'No products were found' message is shown");
    }

    // 3. Header Menu Navigation
    @Test(priority = 3)
    public void verifyHeaderTopMenuNavigation() {
        CommanSection commanSection = new CommanSection(page);

        commanSection.clickBooks();
        AssertUtils.assertTrue(page.url().contains("/books"), "Books page is open");

        commanSection.clickComputers();
        AssertUtils.assertTrue(page.url().contains("/computers"), "Computers page is open");

        commanSection.clickElectronics();
        AssertUtils.assertTrue(page.url().contains("/electronics"), "Electronics page is open");

        commanSection.clickApparelAndShoes();
        AssertUtils.assertTrue(page.url().contains("/apparel-shoes"), "Apparel & Shoes page is open");

        commanSection.clickJewelry();
        AssertUtils.assertTrue(page.url().contains("/jewelry"), "Jewelry page is open");
    }

    // 4. Side Menu Visibility & Category/Manufacturer Click
    @Test(priority = 4)
    public void verifySideMenuNavigation() {
        CommanSection commanSection = new CommanSection(page);

        // Open Books first so the 2-column (.side-2) sidebar is displayed
        commanSection.clickBooks();
        AssertUtils.assertTrue(commanSection.isSideCategoryMenuVisible(), "Side Categories menu should be visible");
        AssertUtils.assertTrue(commanSection.isSideManufacturerMenuVisible(), "Side Manufacturers menu should be visible");
        AssertUtils.assertTrue(commanSection.isSideNewsletterVisible(), "Side Newsletter block should be visible");

        commanSection.clickSideCategory("Computers");
        AssertUtils.assertTrue(page.url().contains("/computers"), "Side menu Computers link opens /computers");

        commanSection.clickSideManufacturer("Tricentis");
        AssertUtils.assertTrue(page.url().contains("/tricentis"), "Side menu Tricentis link opens /tricentis");
    }

    // 5. Footer Section Visibility & Links
    @Test(priority = 5)
    public void verifyFooterSectionLinks() {
        CommanSection commanSection = new CommanSection(page);

        AssertUtils.assertTrue(commanSection.areAllFooterColumnsVisible(), "All 4 footer columns should be visible");

        commanSection.clickFooterLink("Sitemap");
        AssertUtils.assertTrue(page.url().contains("/sitemap"), "Footer Sitemap link opens /sitemap");

        commanSection.clickFooterLink("Contact us");
        AssertUtils.assertTrue(page.url().contains("/contactus"), "Footer Contact us link opens /contactus");
    }
}