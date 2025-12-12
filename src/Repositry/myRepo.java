package Repositry;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class myRepo {

    WebDriver driver;

    public myRepo(WebDriver driver) {
        this.driver = driver;
    }

    // ----- Login -----
    public WebElement loginLink() {
        return driver.findElement(By.xpath("//a[@href='https://www.drishtiias.com/login']"));
    }

    public WebElement username() {
        return driver.findElement(By.xpath("(//input[@class='_aa4b _add6 _ac4d _ap35'])[1]"));
    }

    public WebElement password() {
        return driver.findElement(By.xpath("//input[@fdprocessedid='8xj7q']"));
    }

    public WebElement checkBox() {
        return driver.findElement(By.xpath("(//span[@role='checkbox'])[1]/div"));
    }

    public WebElement submitButton() {
        return driver.findElement(By.xpath("//button[@fdprocessedid='qq14ic']"));
    }

    // ----- Homepage -----
    public WebElement homePage() {
        return driver.findElement(By.xpath("//a[@href='https://www.drishtiias.com/eng']"));
    }

    public WebElement prelims() {
        return driver.findElement(By.xpath("//span[text()='Prelims']"));
    }

    public WebElement syllabus() {
        return driver.findElement(By.xpath("(//a[text()='Syllabus & Strategy'])[1]"));
    }

    public WebElement target() {
        return driver.findElement(By.xpath("//a[@href='https://www.drishtiias.com/upsc-syllabus#prelims-syllabus']"));
    }

    public WebElement endElement() {
        return driver.findElement(By.xpath("//a[@href='https://www.drishtiias.com/drishti-policies/cancellation-refund-policy']"));
    }
}
