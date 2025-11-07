package TestnG;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class amznScroll {
	WebDriver driver;
	
	@BeforeTest
	public void envsetup() {
		driver=new ChromeDriver();
	}
	@Test
	public void scrolldownAmazon() throws InterruptedException {
	driver.get("https://www.amazon.in");
		Thread.sleep(3000);
JavascriptExecutor js=(JavascriptExecutor)driver;

//scroll down by 250 pixels
js.executeScript("window.scrollBy(0, 300)");
System.out.println("Scrolled down by 300 pixels.");
Thread.sleep(2000);


	}


@AfterTest
public void closeBrowser() {
	
	 if (driver != null) {
	        driver.quit();
	        System.out.println("Browser closed successfully.");
	 }


}}








