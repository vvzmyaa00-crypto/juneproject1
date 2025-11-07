package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoGuru {

	WebDriver driver;
	String url="https://demo guru.99.com";

	@Before
	public void envSetup() {
	driver=new ChromeDriver();
	driver.get(url);
	}
	@Test

	public void Guru99logpage()throws InterruptedException{
		driver.findElement(By.name("email")).sendKeys("hfhj@gmail.com");
		driver.findElement(By.id("passwd")).sendKeys("ab001233");
		driver.findElement(By.name("SubmitLogin")).click();

	}
	}

