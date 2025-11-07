package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ANDOR {

	WebDriver driver;
	@Before
	public void envseup() {
		driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
	}
	@Test
	public void close() {
		 WebElement searchbox=driver.findElement(By.xpath("//input[@name='q' and @type='text']"));
		 searchbox.sendKeys("iphone 15");
		 
		 //using OR
		 WebElement search_button=driver.findElement(By.xpath("//button[@type='submit'or contains(@class,'search']"));
	       search_button.click();
		 driver.quit();
	}
}
