package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.UploadfilePage;

import java.nio.file.Path;

public class UploadfileTest  extends BaseTest {
    private String getUploadFilePath() {

        return Path.of(
                System.getProperty("user.dir"),
                "src",
                "test",
                "resources",
                "testdata",
                "Simpleimage.jpeg"
        ).toAbsolutePath().toString();
    }
    @Test
    public void verifySuccessfulFileUpload() {

        String filePath = getUploadFilePath();

        UploadfilePage uploadPage = new HomePage ()
                .clickFileUpload()
                .uploadFile(filePath)
                .clickUpload();

        Assert.assertEquals(
                uploadPage.getSuccessMessage(),
                "File Uploaded!"
        );

        Assert.assertEquals(
                uploadPage.getUploadedFileName(),
                "Simpleimage.jpeg"
        );
    }







}
