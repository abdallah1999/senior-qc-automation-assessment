package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicLoadPage;
import pages.HomePage;

public class DynamicLoadTest  extends BaseTest {

    @Test
    public void verifyDynamicLoading() {

        DynamicLoadPage dynamicPage = new HomePage()
                .clickDynamicLoading()
                .clickExample2()
                .clickStart()
                .waitForLoadingToFinish();

        Assert.assertEquals(
                dynamicPage.getLoadedText(),
                "Hello World!"
        );
    }
}
