package TestnG;

import java.util.ArrayList;
import java.util.Arrays;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowshandle {
	 WebDriver driver;
		String url = "https://www.google.com";

		@BeforeTest
		public void setUp() {
		    driver = new ChromeDriver();
		}


	public void urlSetup() {
		driver.get(url);
		 driver.manage().window().maximize();
	} 
	@Test
	public void windowsHandles() {
		String parentwindow=driver.getWindowHandle();
		System.out.println("Title of google "+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com");
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com");
		System.out.println(driver.getTitle());
		
		ArrayList<String> windowdetails=new ArrayList<>(driver.getWindowHandles());
		
		driver.switchTo().window(windowdetails.get(1));
		System.out.println(driver.getTitle());
}
}
