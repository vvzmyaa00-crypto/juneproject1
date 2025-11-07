package junit.sel;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteXpath {
	WebDriver driver;
	
	@Before
	public void envsetup() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com");
		
	}
	@Test
	public void loginpage() {
		//email
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/form/div[1]/div[1]/input/"));
		
		//password
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div/div[1]/form/input/"));
		
		//login
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div/div[1]/form/button/")).click();
	}
@After
public void browserClose() {
	driver.close();
}
}

