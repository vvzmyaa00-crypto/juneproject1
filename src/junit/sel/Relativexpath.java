package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relativexpath {
WebDriver driver;

@Before
public void envsetup() {
driver=new ChromeDriver();
driver.get("https://www.facebook.com");
}

@Test
public void fblogin() {
	//email
	driver.findElement(By.xpath("//input[@name='email']")).sendKeys("vzmya12@gmail.com");
	
	//password
	driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("abcd234890");
	
	//login
	 driver.findElement(By.xpath("//button[@name='login']")).click();


}
}