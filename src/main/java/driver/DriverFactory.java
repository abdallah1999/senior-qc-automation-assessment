package driver;

import config.ConfigReader;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {

    // to share multible driver while 3 tests run on the same time instance share the same driver on the 3 test, each test thread has it's own webdriver

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public static void initializeDriver() {

        String browser = ConfigReader
                .getProperty("browser")
                .toLowerCase();

        WebDriver webDriver;

        switch (browser) {

            case "chrome":

                ChromeOptions chromeOptions = new ChromeOptions();

                chromeOptions.addArguments("--start-maximized");

                webDriver = new ChromeDriver(chromeOptions);

                break;

            case "firefox":

                webDriver = new FirefoxDriver();

                webDriver.manage().window().maximize();

                break;

            case "edge":

                webDriver = new EdgeDriver();

                webDriver.manage().window().maximize();

                break;

            default:

                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser
                );
        }

        driver.set(webDriver);
    }

    public static WebDriver getDriver() {

        if (driver.get() == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialized. Call initializeDriver() first."
            );
        }

        return driver.get();
    }

    public static void quitDriver() {

        if (driver.get() != null) {

            driver.get().quit();

            driver.remove();
        }
    }
}