package pages;

import org.openqa.selenium.By;

public class DynamicLoadPage extends BasePage {

    private final By example2Link =
            By.linkText("Example 2: Element rendered after the fact");

    private final By startButton =
            By.cssSelector("#start button");

    private final By loadingIndicator =
            By.id("loading");

    private final By finishText =
            By.cssSelector("#finish h4");


    public DynamicLoadPage clickExample2() {

        click(example2Link);

        return this;
    }


    public DynamicLoadPage clickStart() {

        click(startButton);

        return this;
    }


    public DynamicLoadPage waitForLoadingToFinish() {

        wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .invisibilityOfElementLocated(loadingIndicator)
        );

        return this;
    }


    public String getLoadedText() {

        return getText(finishText);
    }
}