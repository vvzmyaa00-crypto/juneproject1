package TestnG;

import org.testng.annotations.Test;

public class invocationCount {

	@Test
	public void titleVerification() {
		System.out.println("Title Verification");
	}
	@Test(invocationCount=3)
	public void TextContains() {
		System.out.println("Text contains");
}
	@Test
	public void currentUrl() {
		System.out.println("display current url");
	}
	@Test
	public void pagescreenshot() {
		System.out.println("screenshot");
		
	}
	@Test
	public void brokenLinks() {
		System.out.println("brokenLinks");
	}
}