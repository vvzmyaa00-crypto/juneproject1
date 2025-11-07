package TestnG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class datepick {

	WebDriver driver;
	String url="https://demo.automationtesting.in/Datepicker.html";
	
	@BeforeTest
	public void envSetup() {
		driver=new ChromeDriver();
	}
		
		@BeforeMethod
		public void urlSetup() {
			driver.get(url);
			 driver.manage().window().maximize();
		}
		public void Datepick() {
			//date value
			driver.findElement(By.xpath("//*[@id=\"datepicker2\"]")).sendKeys("04-09-2025");
			//close
			driver.findElement(By.xpath("/html/body/div[2]/div/div[3]/a[2]")).click();
		}
}


