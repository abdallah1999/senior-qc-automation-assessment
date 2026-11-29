package pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

    // Locators
    private final By fileUploadLink =
            By.linkText("File Upload");

    private final By dynamicLoadingLink =
            By.linkText("Dynamic Loading");


    // Navigate to File Upload page
    public  UploadfilePage clickFileUpload() {

        click(fileUploadLink);
        return new UploadfilePage();
    }

    // Navigate to Dynamic Loading page
    public DynamicLoadPage clickDynamicLoading() {

        click(dynamicLoadingLink);
        return new DynamicLoadPage();
    }

    // Verify homepage
    public boolean isHomePageDisplayed() {

        return isDisplayed(fileUploadLink)
                && isDisplayed(dynamicLoadingLink);
    }
}