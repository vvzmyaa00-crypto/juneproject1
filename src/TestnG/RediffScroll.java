package TestnG;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RediffScroll {
WebDriver driver;
	
	@BeforeTest
	public void envsetup() {
		driver=new ChromeDriver();
	}
		@Test
		public void elementrediff() throws InterruptedException {
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
			Thread.sleep(3000);
			WebElement element=driver.findElement(By.xpath("//input[@id='Register']"));
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("arguments[0].scrollIntoview();",element);
	}

}
