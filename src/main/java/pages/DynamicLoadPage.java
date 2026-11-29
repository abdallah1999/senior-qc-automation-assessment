package pages;

import org.openqa.selenium.By;

public class DynamicLoadPage extends BasePage {

    // Locators
    private final By example2Link =
            By.linkText("Example 2: Element rendered after the fact");

    private final By startButton =
            By.cssSelector("#start button");

    private final By loadingIndicator =
            By.id("loading");

    private final By finishText =
            By.cssSelector("#finish h4");


    // Click Example 2
    public DynamicLoadPage clickExample2() {

        click(example2Link);

        return this;
    }


    // Click Start
    public DynamicLoadPage clickStart() {

        click(startButton);

        return this;
    }


    // Wait for loading to finish
    public DynamicLoadPage waitForLoadingToFinish() {

        wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .invisibilityOfElementLocated(loadingIndicator)
        );

        return this;
    }


    // Get displayed result
    public String getLoadedText() {

        return getText(finishText);
    }
}