package pages;

import config.ConfigReader;
import driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage() {

        this.driver = DriverFactory.getDriver();

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds( ConfigReader.getIntProperty("explicit.wait"))

        );
    }

    protected WebElement waitForElementVisible(By locator) {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForElementClickable(By locator) {

        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {

        waitForElementClickable(locator).click();
    }



    protected String getText(By locator) {

        return waitForElementVisible(locator).getText();
    }

    protected void uploadFile(By locator, String filePath) {

        waitForElementVisible(locator).sendKeys(filePath);
    }

}