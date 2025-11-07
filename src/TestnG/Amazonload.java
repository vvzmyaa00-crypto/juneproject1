package TestnG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazonload {
	 WebDriver driver;
		String url = "https://www.amazon.in/";

		@BeforeTest
		public void setUp() {
		    driver = new ChromeDriver();
		}


	public void urlSetup() {
		driver.get(url);
		 driver.manage().window().maximize();
	} 
		 @Test
		 public void amazonaddTocart() {
			 driver.findElement(By.xpath("//img[@alt='ACs']")).click();
		 }
		 @Test
		 public void addtoCart() throws InterruptedException {
			 WebElement addtoCart = driver.findElement(By.xpath("//button[@id='a-autoid-1-announce']"));
			 addtoCart.click();
			 Thread.sleep(3000);
		 }
}

