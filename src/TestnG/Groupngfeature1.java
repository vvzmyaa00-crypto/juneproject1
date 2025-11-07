package TestnG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;
public class Groupngfeature1 {

	@Test(groups = {"sanity"})
    public void titleVerification() {
        System.out.println("Title verification");
    }

    @Test(groups = {"sanity"})
    public void pageSourceTextContains() {
        System.out.println("Text contains");
    }

    @Test(groups = {"sanity", "regression"})
    public void currentUrl() {
        System.out.println("Display current url");
    }

    @Test
    public void pageScreenshot() {
        System.out.println("Screenshot");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After method executed");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("After test executed");
    }
}

