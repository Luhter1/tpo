package tpo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

public class ExploreTest extends BaseTest {

    @Test
    @DisplayName("UC5: Explore page loads with content")
    public void explorePageLoads() {
        driver.get(BASE_URL + "/explore");

        // URL should contain explore
        assertTrue(driver.getCurrentUrl().contains("/explore"),
                "Should be on explore page");

        // Page should have content — look for post elements or trending section
        waitForElementVisible(By.xpath("//article | //div[contains(@class, 'post')] | //section"));

        // Heading or title should indicate explore content
        var body = driver.findElement(By.xpath("//body"));
        assertTrue(body.isDisplayed(), "Body content should be visible");
    }

    @Test
    @DisplayName("UC6: Trending page shows content")
    public void trendingPageShowsContent() {
        driver.get(BASE_URL + "/explore/trending");

        // URL should contain trending
        assertTrue(driver.getCurrentUrl().contains("trending"),
                "Should be on trending page");

        // Page should have content — look for posts or content containers
        waitForElementVisible(By.xpath("//article | //div[contains(@class, 'post')] | //section | //main"));

        // Verify there is actual content on the page
        var contentElements = driver.findElements(By.xpath(
                "//article | //div[contains(@class, 'post')] | //div[contains(@class, 'timeline')]"));
        assertFalse(contentElements.isEmpty(),
                "Trending page should contain content elements");
    }
}
