package com.testDemoWebshop.tests;
/**
 * Transactional Test Scripts - Cooman HEader Footer Link Page
 * @author DivyanshGupta
 * @createdDate 22 Dec 2026
 * */
import com.testDemoWebshop.base.BaseTest;
import com.testDemoWebshop.pages.CommanSection;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CommonSectionTest extends BaseTest {

    // 1. Product Search: Valid product
    @Test(priority = 1)
    public void verifyValidProductSearch() {
        CommanSection commanSection = new CommanSection(page);
        Assert.assertTrue(commanSection.isSearchBoxVisible(), "Search box should be visible");

        commanSection.searchProduct("Book");
        Assert.assertTrue(page.url().contains("/search"), "Did not navigate to search results page");
        Assert.assertTrue(page.locator(".product-item").count() > 0, "Expected search results for 'Book'");
    }

    // 2. Product Search: Invalid product (no results)
    @Test(priority = 2)
    public void verifyInvalidProductSearchShowsNoResults() {
        CommanSection commanSection = new CommanSection(page);

        commanSection.searchProduct("xyznonexistentproduct999");
        Assert.assertTrue(page.url().contains("/search"), "Did not navigate to search results page");
        Assert.assertTrue(page.locator(".search-results")
                        .getByText("No products were found")
                        .isVisible(),
                "Expected 'No products were found' message");
    }

    // 3. Header Menu Navigation
    @Test(priority = 3)
    public void verifyHeaderTopMenuNavigation() {
        CommanSection commanSection = new CommanSection(page);

        commanSection.clickBooks();
        Assert.assertTrue(page.url().contains("/books"), "Did not navigate to Books");

        commanSection.clickComputers();
        Assert.assertTrue(page.url().contains("/computers"), "Did not navigate to Computers");

        commanSection.clickElectronics();
        Assert.assertTrue(page.url().contains("/electronics"), "Did not navigate to Electronics");

        commanSection.clickApparelAndShoes();
        Assert.assertTrue(page.url().contains("/apparel-shoes"), "Did not navigate to Apparel & Shoes");

        commanSection.clickJewelry();
        Assert.assertTrue(page.url().contains("/jewelry"), "Did not navigate to Jewelry");
    }

    // 4. Side Menu Visibility & Category/Manufacturer Click
    @Test(priority = 4)
    public void verifySideMenuNavigation() {
        CommanSection commanSection = new CommanSection(page);

        // Open Books first so the 2-column (.side-2) sidebar is displayed
        commanSection.clickBooks();
        Assert.assertTrue(commanSection.isSideCategoryMenuVisible(), "Side Categories menu should be visible");
        Assert.assertTrue(commanSection.isSideManufacturerMenuVisible(), "Side Manufacturers menu should be visible");
        Assert.assertTrue(commanSection.isSideNewsletterVisible(), "Side Newsletter block should be visible");

        commanSection.clickSideCategory("Computers");
        Assert.assertTrue(page.url().contains("/computers"), "Side menu Computers link did not navigate to /computers");

        commanSection.clickSideManufacturer("Tricentis");
        Assert.assertTrue(page.url().contains("/tricentis"), "Side menu Tricentis link did not navigate to /tricentis");
    }

    // 5. Footer Section Visibility & Links
    @Test(priority = 5)
    public void verifyFooterSectionLinks() {
        CommanSection commanSection = new CommanSection(page);

        Assert.assertTrue(commanSection.areAllFooterColumnsVisible(), "All 4 footer columns should be visible");

        commanSection.clickFooterLink("Sitemap");
        Assert.assertTrue(page.url().contains("/sitemap"), "Footer Sitemap link did not navigate to /sitemap");

        commanSection.clickFooterLink("Contact us");
        Assert.assertTrue(page.url().contains("/contactus"), "Footer Contact us link did not navigate to /contactus");
    }
}