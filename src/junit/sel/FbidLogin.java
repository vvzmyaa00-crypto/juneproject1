package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FbidLogin {
	WebDriver driver;
	String url="https://www.Facebook.com";
	
	@Before
	public void envSetup() {
	 driver=new ChromeDriver();
	driver.get(url);
	}
	@Test
	public void fblogpage()throws InterruptedException{
	driver.findElement(By.name("email")).sendKeys("abcde@gmail.com");
	Thread.sleep(1000);
	driver.findElement(By.id("Pass")).sendKeys("ab001233");
	Thread.sleep(1000);
	driver.findElement(By.name("Login")).click();

}
}