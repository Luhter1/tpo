package tpo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.*;

public class AuthPagesTest extends BaseTest {

    @Test
    @DisplayName("UC3: Registration page displays form elements")
    public void registrationPageDisplaysForm() {
        driver.get(BASE_URL + "/register");

        // Page should load
        assertTrue(driver.getCurrentUrl().contains("register"),
                "Should be on register page");

        // Email input field should be present
        waitForElementVisible(By.xpath("//input[@name='email']"));
        assertTrue(driver.findElement(By.xpath("//input[@name='email']")).isDisplayed(),
                "Email input should be visible");

        // Password input field should be present
        waitForElementVisible(By.xpath("//input[@name='password']"));
        assertTrue(driver.findElement(By.xpath("//input[@name='password']")).isDisplayed(),
                "Password input should be visible");

        // Sign up submit button
        waitForElementVisible(By.xpath("//button[@aria-label='Sign up' and @type='submit']"));
        assertTrue(driver.findElement(By.xpath(
                "//button[@aria-label='Sign up' and @type='submit']")).isDisplayed(),
                "Sign up button should be visible");
    }

    @Test
    @DisplayName("UC4: Login page displays form elements")
    public void loginPageDisplaysForm() {
        driver.get(BASE_URL + "/login");

        // Page should load
        assertTrue(driver.getCurrentUrl().contains("login"),
                "Should be on login page");

        // Email input field should be present
        waitForElementVisible(By.xpath("//input[contains(@name, 'email') or contains(@type, 'email')]"));
        assertTrue(driver.findElement(By.xpath(
                "//input[contains(@name, 'email') or contains(@type, 'email')]")).isDisplayed(),
                "Email input should be visible");

        // Password input field should be present
        waitForElementVisible(By.xpath("//input[contains(@name, 'password') or contains(@type, 'password')]"));
        assertTrue(driver.findElement(By.xpath(
                "//input[contains(@name, 'password') or contains(@type, 'password')]")).isDisplayed(),
                "Password input should be visible");

        // Log in submit button
        waitForElementVisible(By.xpath("//button[@aria-label='Log in' and @type='submit']"));
        assertTrue(driver.findElement(By.xpath(
                "//button[@aria-label='Log in' and @type='submit']")).isDisplayed(),
                "Log in button should be visible");

        // "Sign up" link should be present on login page
        waitForElementVisible(By.xpath("//a[contains(@href, 'register')]"));
        assertTrue(driver.findElement(By.xpath(
                "//a[contains(@href, 'register')]")).isDisplayed(),
                "Sign up link should be visible on login page");
    }
}
