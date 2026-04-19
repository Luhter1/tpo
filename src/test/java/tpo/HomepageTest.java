package tpo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

public class HomepageTest extends BaseTest {

    @Test
    @DisplayName("UC1: Homepage loads with key elements")
    public void homepageLoads() {
        driver.get(BASE_URL + "/");

        // Page title should contain "Tumblr"
        assertTrue(driver.getTitle().toLowerCase().contains("tumblr"),
                "Page title should contain 'Tumblr'");

        // Sign up button should be present
        waitForElementVisible(By.xpath("//a[contains(text(), 'Sign up') or contains(@href, 'register')]"));
        assertTrue(driver.findElement(By.xpath(
                "//a[contains(text(), 'Sign up') or contains(@href, 'register')]")).isDisplayed(),
                "Sign up link should be visible");

        // Log in button should be present
        waitForElementVisible(By.xpath("//a[contains(text(), 'Log in') or contains(@href, 'login')]"));
        assertTrue(driver.findElement(By.xpath(
                "//a[contains(text(), 'Log in') or contains(@href, 'login')]")).isDisplayed(),
                "Log in link should be visible");
    }

    @Test
    @DisplayName("UC2: Navigation works - Explore link")
    public void exploreNavigationWorks() {
        driver.get(BASE_URL + "/");

        // Find and click the Explore link
        waitForElementClickable(By.xpath("//a[contains(@href, '/explore')]"));
        driver.findElement(By.xpath("//a[contains(@href, '/explore')]")).click();

        // Should navigate to explore page
        waitForElementVisible(By.xpath("//body"));
        assertTrue(driver.getCurrentUrl().contains("/explore"),
                "Should navigate to explore page");
    }

    @Test
    @DisplayName("UC2: Navigation works - Communities link")
    public void communitiesNavigationWorks() {
        driver.get(BASE_URL + "/");

        // Find and click the Communities link
        waitForElementClickable(By.xpath("//a[contains(@href, '/communities')]"));
        driver.findElement(By.xpath("//a[contains(@href, '/communities')]")).click();

        // Should navigate to communities page
        waitForElementVisible(By.xpath("//body"));
        assertTrue(driver.getCurrentUrl().contains("/communities"),
                "Should navigate to communities page");
    }

    @Test
    @DisplayName("UC9: Search bar accepts input")
    public void searchBarAcceptsInput() {
        driver.get(BASE_URL + "/");

        // Find the search input
        waitForElementVisible(By.xpath(
                "//input[contains(@name, 'q') or contains(@name, 'query') or contains(@name, 'search') or contains(@type, 'search')]"));

        var searchInput = driver.findElement(By.xpath(
                "//input[contains(@name, 'q') or contains(@name, 'query') or contains(@name, 'search') or contains(@type, 'search')]"));

        assertTrue(searchInput.isDisplayed(), "Search input should be visible");

        searchInput.sendKeys("cats");
        assertEquals("cats", searchInput.getAttribute("value"),
                "Search input should contain the typed text");
    }
}
