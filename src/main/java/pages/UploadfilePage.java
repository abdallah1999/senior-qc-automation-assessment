package pages;

import org.openqa.selenium.By;

import java.nio.file.Files;
import java.nio.file.Path;

public class UploadfilePage extends BasePage {

    private final By fileInput =
            By.id("file-upload");

    private final By uploadButton =
            By.id("file-submit");

    private final By successMessage =
            By.tagName("h3");

    private final By uploadedFileName =
            By.id("uploaded-files");


    public UploadfilePage uploadFile(String filePath) {

        Path path = Path.of(filePath);

        if (!Files.isRegularFile(path)) {
            throw new IllegalArgumentException(
                    "File does not exist: " + filePath
            );
        }

        uploadFile(fileInput, path.toAbsolutePath().toString());

        return this;
    }
    // use this to cont calling the methods on the same PO

    public UploadfilePage clickUpload() {

        click(uploadButton);

        return this;
    }

    public String getSuccessMessage() {

        return getText(successMessage);
    }


    public String getUploadedFileName() {

        return getText(uploadedFileName);
    }


    public boolean isUploadSuccessful() {

        return isDisplayed(uploadedFileName)
                && getSuccessMessage().equals("File Uploaded!");
    }

}