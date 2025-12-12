package Common_Assertions;

import org.openqa.selenium.*;
import org.testng.Assert;

public class Assertions {

    WebDriver driver;

    public Assertions(WebDriver driver) {
        this.driver = driver;
    }

    // Page title assertion
    public void assertTitle(String expected) {
        Assert.assertEquals(driver.getTitle(), expected, "❌ Title mismatch!");
    }

    // Verify element visible
    public void assertVisible(WebElement element) {
        Assert.assertTrue(element.isDisplayed(), "❌ Element not visible!");
    }

    // Verify element clickable
    public void assertClickable(WebElement element) {
        Assert.assertTrue(element.isEnabled(), "❌ Element is not clickable!");
    }

    // Text assertion
    public void assertText(WebElement element, String expected) {
        Assert.assertEquals(element.getText(), expected, "❌ Text mismatch!");
    }

    // URL assertion
    public void assertUrl(String expectedUrl) {
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "❌ URL mismatch!");
    }

    // Custom assertion
    public void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }
}
