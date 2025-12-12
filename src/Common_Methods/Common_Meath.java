package Common_Methods;

import java.io.File;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Common_Meath {

    // Launch Chrome
    public WebDriver launchChrome() {
        System.setProperty(
            "webdriver.chrome.driver",
            "C:\\Users\\Dell\\OneDrive\\Documents\\Onedrive Data\\Desktop\\Automation\\SeleniumAutomation\\lib\\chromedriver-win64\\chromedriver.exe"
        );

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        return driver;
    }

    // Open Application
    public void launchApplication(WebDriver driver) throws Exception {
        driver.get("https://www.drishtiias.com/");
        Thread.sleep(2000);
    }

    // Screenshot
    public void takingScreenshot(WebDriver driver) throws Exception {
        TakesScreenshot scrshot = (TakesScreenshot) driver;
        File src = scrshot.getScreenshotAs(OutputType.FILE);

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss"));
        Path dest = Paths.get("screenshotpro", "File_" + timestamp + ".png");

        Files.createDirectories(dest.getParent());
        Files.copy(src.toPath(), dest);
    }

    // Scroll using JS
    public void scrollBy(WebDriver driver, int value) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0," + value + ")");
    }

    // Check element in viewport
    public boolean isInView(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return (Boolean) js.executeScript(
                "var elem = arguments[0];" +
                "var rect = elem.getBoundingClientRect();" +
                "return (rect.top >= 0 && rect.bottom <= window.innerHeight);",
                element
        );
    }
}
