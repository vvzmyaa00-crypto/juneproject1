package TestnG;

import org.junit.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;

public class DependsOnMethod {
	@Test
	public void titleVerification() {
		System.out.println("Title verification");
	}
	@Test(dependsOnMethods= {"currentUrl"},priority=-1);
	public void pageSourceTextContains() {
		System.out.println("Text contains");
}
	@Test
	public void currenturl() {
		System.out.println("Display current url");
	}
	@Test(dependsOnMethods= {"current url"},priority=-1);
	public void pagescreenshot() {
		System.out.println("screenshot");
	}
	@Test
	public void brokenLinks() {
		System.out.println("BrokenLinks");
	}
	@AfterMethod
	public void tabClose() {
		System.out.println("Tab Closing");
	}

	@AfterTest
	public void browserclose() {
		System.out.println("Browser closing");
	}
