package TestnG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class PriorityFeature {
	@Test(priority=2)
	public void titleVerification() {
		System.out.println("Title verification");
	}
	@Test
	public void pageSourceTextContains() {
		System.out.println("Text contains");
		
	}
	
	
	@Test(priority=2)
	public void currenturl() {
		System.out.println("Display current url");
	}
	@Test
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
}
	
	