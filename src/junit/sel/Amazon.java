package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
	WebDriver driver;

	@Before
	public void envsetup() {
	driver=new ChromeDriver();
	driver.get("https://www.amazon.in");
	}
	
	@Test
	public void AmazonSearch() {
		//search Text field
		WebElement search1=driver.findElement(By.name("field-keywords"));
		search1.sendKeys("mobiles");
		search1.submit();
		
	//click hello sign in
		WebElement signin=driver.findElement(By.id("nav-link-accountList"));
		//enter invalid email ID click continue
		driver.findElement(By.name("email")).sendKeys("90876");
		//Navigate back to home page
		driver.navigate().back();
		driver.navigate().back();
		//click cart icon
		driver.findElement(By.id("nav-cart-count")).click();
		//click hamburger menu
		driver.findElement(By.id("hm-icon nav-sprite")).click();
		
	}
}
