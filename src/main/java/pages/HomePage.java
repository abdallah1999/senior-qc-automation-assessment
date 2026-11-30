package pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private final By fileUploadLink =
            By.linkText("File Upload");

    private final By dynamicLoadingLink =
            By.linkText("Dynamic Loading");


    public  UploadfilePage clickFileUpload() {

        click(fileUploadLink);
        return new UploadfilePage();
    }

    public DynamicLoadPage clickDynamicLoading() {

        click(dynamicLoadingLink);
        return new DynamicLoadPage();
    }

}