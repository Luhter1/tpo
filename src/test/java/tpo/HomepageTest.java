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

        // Sign up button should be present (it's a <button> with aria-label)
        waitForElementVisible(By.xpath("//button[contains(@aria-label, 'Sign up')]"));
        assertTrue(driver.findElement(By.xpath(
                "//button[contains(@aria-label, 'Sign up')]")).isDisplayed(),
                "Sign up button should be visible");

        // Log in button should be present
        waitForElementVisible(By.xpath("//button[contains(@aria-label, 'Log in')]"));
        assertTrue(driver.findElement(By.xpath(
                "//button[contains(@aria-label, 'Log in')]")).isDisplayed(),
                "Log in button should be visible");
    }

    @Test
    @DisplayName("UC2: Navigation works - Explore link")
    public void exploreNavigationWorks() {
        driver.get(BASE_URL + "/");

        // Find and click the Explore link in the navigation
        waitForElementClickable(By.xpath("//a[contains(@href, '/explore')]"));
        driver.findElement(By.xpath("//a[contains(@href, '/explore')]")).click();

        // Wait for URL to change and page to load
        wait.until(d -> d.getCurrentUrl().contains("/explore"));
        assertTrue(driver.getCurrentUrl().contains("/explore"),
                "Should navigate to explore page");

        // Verify the explore page loaded by checking the page title
        wait.until(d -> d.getTitle().toLowerCase().contains("trending"));
        assertTrue(driver.getTitle().toLowerCase().contains("trending"),
                "Page title should contain 'Trending' after navigating to Explore");
    }

    @Test
    @DisplayName("UC2: Navigation works - Communities link")
    public void communitiesNavigationWorks() {
        driver.get(BASE_URL + "/");

        // Find and click the Communities link in the navigation
        waitForElementClickable(By.xpath("//a[contains(@href, '/communities')]"));
        driver.findElement(By.xpath("//a[contains(@href, '/communities')]")).click();

        // Wait for URL to change and page to load
        wait.until(d -> d.getCurrentUrl().contains("/communities"));
        assertTrue(driver.getCurrentUrl().contains("/communities"),
                "Should navigate to communities page");

        // Verify the nav now shows Communities link as current page
        waitForElement(By.xpath("//a[contains(@href, '/communities')]//span[contains(text(), 'Communities')]"));
    }

    @Test
    @DisplayName("UC5: Search bar accepts input")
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
