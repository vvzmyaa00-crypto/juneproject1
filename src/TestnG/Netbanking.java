package TestnG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Netbanking {

	 WebDriver driver;
	String url = "https://netbanking.hdfcbank.com/netbanking/";

	@BeforeTest
	public void setUp() {
	    driver = new ChromeDriver();
	}


public void urlSetup() {
	driver.get(url);
	 driver.manage().window().maximize();
}
	 @Test
	    public void frameHandling() {
		 WebElement frame=driver.findElement(By.xpath("/html/frameset/frameset/frame"));
		 driver.switchTo().frame(frame);
		 driver.findElement(By.name("fldLoginUserId"));
}
}