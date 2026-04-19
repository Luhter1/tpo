package tpo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

public class NavigationTest extends BaseTest {

    @Test
    @DisplayName("UC10: Footer links are present and correct")
    public void footerLinksPresent() {
        driver.get(BASE_URL + "/explore/trending");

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

}
