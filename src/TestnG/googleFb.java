package TestnG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class googleFb {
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
	public void windowOrHndler() throws InterruptedException {
		
		String parentwindow=driver.getWindowHandle();
		System.out.println("Title of google "+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com");
		driver.findElement(By.name("email")).sendKeys("zxcv1234@gmail.com");
		Thread .sleep(3000);
		driver.close();
		driver.switchTo().window(parentwindow);
		System.out.println(driver.getTitle());
	}
}
