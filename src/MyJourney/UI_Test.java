package MyJourney;

import org.testng.annotations.*;
import org.openqa.selenium.*;
import Common_Methods.Common_Meath;
import Common_Assertions.Assertions;
import Repositry.myRepo;

public class UI_Test {

    WebDriver driver;
    Common_Meath cm;
    myRepo mr;
    Assertions ar;

    @BeforeClass
    public void beforeClass() {
        cm = new Common_Meath();
        driver = cm.launchChrome();
        mr = new myRepo(driver);
        ar = new Assertions(driver);
    }

    @BeforeMethod
    public void beforeMethod() throws Exception {
        cm.launchApplication(driver);
    }

    @Test
    public void uiTest() throws Exception {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        long pageHeight = (long) js.executeScript("return document.body.scrollHeight;");

        // Navigation
        mr.homePage().click();
        mr.prelims().click();
        mr.syllabus().click();
        mr.target().click();

        int scrollValue = 0;

        for (int i = 1; i <= pageHeight / 414; i++) {

            cm.scrollBy(driver, scrollValue);
            Thread.sleep(2000);

            // Screenshot
            cm.takingScreenshot(driver);

            // Check End Condition
            boolean reached = cm.isInView(driver, mr.endElement());
            if (reached) {
                break;
            }

            scrollValue += 414;
            driver.navigate().refresh();
            Thread.sleep(2000);
        }

        System.out.println("UI TEST Completed");
    }

    @AfterClass
    public void afterClass() {
        driver.close();
    }
}
