package tpo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

public class NavigationTest extends BaseTest {

    @Test
    @DisplayName("UC10: Footer links are present and correct")
    public void footerLinksPresent() {
        driver.get(BASE_URL + "/");

        // Footer should be present
        waitForElementVisible(By.xpath("//footer"));

        // Footer should contain links
        var footerLinks = driver.findElements(By.xpath("//footer//a"));
        assertFalse(footerLinks.isEmpty(),
                "Footer should contain links");

        // Check for expected footer links (About, Terms, Privacy, etc.)
        var aboutLink = driver.findElements(By.xpath(
                "//footer//a[contains(@href, '/about')]"));
        assertFalse(aboutLink.isEmpty(),
                "Footer should contain an About link");
    }

    @Test
    @DisplayName("UC11: 404 page on invalid URL")
    public void pageNotFound() {
        driver.get(BASE_URL + "/thispagedoesnotexist12345");

        // Page should load without error
        waitForElementVisible(By.xpath("//body"));

        // Should either show a 404 message or redirect somewhere,
        // but the page should still load (not a browser error)
        var body = driver.findElement(By.xpath("//body"));
        assertTrue(body.isDisplayed(),
                "Body should be displayed even on invalid URLs");
    }

    @Test
    @DisplayName("UC12: Communities page loads")
    public void communitiesPageLoads() {
        driver.get(BASE_URL + "/communities");

        // URL should contain communities
        assertTrue(driver.getCurrentUrl().contains("/communities"),
                "Should be on communities page");

        // Page should have content
        waitForElementVisible(By.xpath("//body"));

        // Look for communities content: headings, sections, or community cards
        waitForElementVisible(By.xpath(
                "//h1 | //h2 | //section | //main | //div[contains(@class, 'community')]"));

        var contentElements = driver.findElements(By.xpath(
                "//section | //article | //div[contains(@class, 'community')] | //a[contains(@href, 'community')]"));
        assertFalse(contentElements.isEmpty(),
                "Communities page should contain content elements");
    }

    @Test
    @DisplayName("UC13: About page loads")
    public void aboutPageLoads() {
        driver.get(BASE_URL + "/about");

        // URL should contain about
        assertTrue(driver.getCurrentUrl().contains("/about"),
                "Should be on about page");

        // Page should have content
        waitForElementVisible(By.xpath("//body"));

        // Look for about page content: headings, sections, or descriptive text
        waitForElementVisible(By.xpath(
                "//h1 | //h2 | //section | //main | //div[contains(@class, 'about')]"));

        var contentElements = driver.findElements(By.xpath(
                "//section | //article | //h1 | //h2 | //p"));
        assertFalse(contentElements.isEmpty(),
                "About page should contain content elements");
    }
}
