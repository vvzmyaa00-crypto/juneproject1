package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ButtonVerification {
	WebDriver driver;
	@Before
	public void envsetup() {
		driver=new ChromeDriver();
	}
	@Test
	public void googlesearchbutton() {
		driver.get("https.//www.google.com");
		WebElement ele=driver.findElement(By.name("btnk"));
				String value=ele.getAttribute("Value");
				System.out.println("button name:"+value);;
	}
	@Test
	public void googlesearchbtn2() {
		driver.get("https.//www.google.com");
		System.out.println(driver.findElement(By.name("btnk")).getAttribute("value"));
	}
	@Test
	public void fbloginbtn() {
		driver.get("https.//www.google.com");
		WebElement ele=driver.findElement(By.name("login"));
		String btn=ele.getText();
		System.out.println("fb button name:"+btn);
		
	}
	@Test
	public void fbloginbtn2() {
		driver.get("https://www.facebook.com");
		System.out.println(driver.findElement(By.name("login")).getText());
	}
	}


	