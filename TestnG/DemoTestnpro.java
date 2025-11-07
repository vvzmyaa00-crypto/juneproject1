package TestnG;

public class DemoTestnpro {
@BeforeTest
public void browserSetup() {
	System.out.println("ChromeBrowser");
}
@Beforemethod
public void urlSetup() {
	System.out.println("Url load");

}
@Test
public void titleVerification() {
	System.out.println("Title verification");
	
}
@Test
public void pageSourceTextContains() {
	System.out.println("Text contains");
	
}
@Test
public void Current url() {
	System.out.println("Display current url");
	
@Test
public void pageScreenshot() {
	System.out.println("screen shot");
	
}

@Test
public void brokenLinks() {
	System.out.println("BrokenLinks");
}
@Aftermethod
public void tabClose() {
	System.out.println("Tab Closing");
}
@AfterTest
public void browserclose() {
	System.out.println("Browser closing");
}
}
