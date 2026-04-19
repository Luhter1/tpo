package tpo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

public class TaggedPageTest extends BaseTest {

    @Test
    @DisplayName("UC7: Tagged page displays tagged posts")
    public void taggedPageDisplaysPosts() {
        driver.get(BASE_URL + "/tagged/art");

        // URL should contain tagged/art
        assertTrue(driver.getCurrentUrl().contains("/tagged/art"),
                "Should be on tagged/art page");

        // Page title or heading should reference the tag
        waitForElementVisible(By.xpath("//body"));

        // Look for tag-related content: tag header, posts, or tag name display
        waitForElementVisible(By.xpath(
                "//h1[contains(text(), 'art') or contains(text(), 'Art')] | " +
                "//h2[contains(text(), 'art') or contains(text(), 'Art')] | " +
                "//div[contains(@class, 'tag')] | " +
                "//article | //div[contains(@class, 'post')]"));

        // Verify posts or content exists
        var contentElements = driver.findElements(By.xpath(
                "//article | //div[contains(@class, 'post')] | //div[contains(@class, 'timeline')]"));
        assertFalse(contentElements.isEmpty(),
                "Tagged page should contain post content");
    }
}
