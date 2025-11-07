package TestnG;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SetWindowhandle {
	 WebDriver driver;
		String url = "https://demo.guru99.com/popup.php";

		@BeforeTest
		public void setUp() {
		    driver = new ChromeDriver();
		    driver.get(url);;
}
		@Test
		public void windowHandler() {
			String parentWindow=driver.getWindowHandle();
			System.out.println("parent window= "+driver.getTitle());
			driver.findElement(By.xpath("/html/body/p/a")).click();
			
			Set<String>allWindowHandles=driver.getWindowHandles();
			for(String handle:allWindowHandles) {
				if(handle.equalsIgnoreCase(parentWindow)) {
					driver.switchTo().window(handle);
					driver.findElement(By.name("emailid")).sendKeys("abc1234@gmail.com");
					driver.findElement(By.name("btnLogin")).click();
					
					driver.close();
				}
				driver.switchTo().window(parentWindow);
				}
			}
		}
