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

    // Wait until element is visible
    protected WebElement waitForElementVisible(By locator) {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    protected void waitForElementInvisibility(By locator) {

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    // Wait until element is clickable
    protected WebElement waitForElementClickable(By locator) {

        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Click element
    protected void click(By locator) {

        waitForElementClickable(locator).click();
    }

    // Enter text
    protected void sendKeys(By locator, String text) {

        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    // Get element text
    protected String getText(By locator) {

        return waitForElementVisible(locator).getText();
    }

    // Check if element is displayed
    protected boolean isDisplayed(By locator) {

        try {
            return waitForElementVisible(locator).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    // Get attribute
    protected String getAttribute(By locator, String attribute) {

        return waitForElementVisible(locator)
                .getAttribute(attribute);
    }

    // Upload file
    protected void uploadFile(By locator, String filePath) {

        waitForElementVisible(locator).sendKeys(filePath);
    }

    // Get current page URL
    protected String getCurrentUrl() {

        return driver.getCurrentUrl();
    }

    // Get page title
    protected String getPageTitle() {

        return driver.getTitle();
    }
}