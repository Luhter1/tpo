package tpo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

public class BlogPageTest extends BaseTest {

    @Test
    @DisplayName("UC8: Individual blog page loads")
    public void blogPageLoads() {
        driver.get(BASE_URL + "/staff");

        // URL should contain staff
        assertTrue(driver.getCurrentUrl().contains("/staff"),
                "Should be on staff blog page");

        // Blog page should have content — avatar, posts, or header
        waitForElementVisible(By.xpath("//body"));

        // Look for blog-specific elements: avatar, blog title, or posts
        waitForElementVisible(By.xpath(
                "//img[contains(@class, 'avatar') or contains(@alt, 'avatar') or contains(@class, 'blog')] | " +
                "//article | //div[contains(@class, 'post')] | " +
                "//h1 | //header"));

        // Blog should have some posts
        var contentElements = driver.findElements(By.xpath(
                "//article | //div[contains(@class, 'post')] | //div[contains(@class, 'timeline')] | //img"));
        assertFalse(contentElements.isEmpty(),
                "Blog page should contain content elements");
    }
}
