package junit.sel;

import java.io.InterruptedIOException;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class rediffmail2 {
	WebDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void selectCountryAndcity()throws InterruptedException{
		//select country
		WebElement country=driver.findElement(By.id("//*[@name='country102feaae']"));
		Select s8=new Select(country);
		s8.selectByVisibleText("india");
		
		//select city
		WebElement cityDropdown=driver.findElement(By.id("//*[@name='cityfa7a1b36']"));
		Select cityselect=new Select(cityDropdown);
		cityselect.selectByVisibleText("Goa");
		Thread.sleep(2000);
	}
@After
public void closeBrowser() {
	driver.quit();
}
}
