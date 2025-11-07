package TestnG;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RightClickDoubleclick {
WebDriver driver;
String url="https://demo.guru99.com/test/simple_context_menu.html";


@BeforeTest
public void envSetup() {
	driver=new ChromeDriver();
}
@BeforeMethod
public void urlSetup() {
	driver.get(url);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
@Test
public void rightClickTest() throws InterruptedException {
	Actions act = new Actions(driver);
	WebElement rightclick = driver.findElement(By.xpath("//span[text()='right click me']"));

		
		//perform right click
		act.moveToElement(rightclick).contextClick().build().perform();
		
		// click one options  in rightclick
		WebElement edit = driver.findElement(By.xpath("//span[text()='Edit']"));
		edit.click();
		
		//handle alert box
		Alert a = driver.switchTo().alert();
		String alert = a.getText();
		Thread.sleep(1000);
		
		// click paste option
		act.contextClick(rightclick).perform();
	WebElement paste = driver.findElement(By.xpath("//span[text()='Paste']"));
	paste.click();
	
	driver.switchTo().alert().accept();
	
	//Alert al=driver.switchTo().alert();
	//String alert1 = al.getText();
	Thread.sleep(1000);
	
	
   //double click element
	WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
	act.doubleClick(doubleclick).perform();
	
	driver.switchTo().alert().accept();
}



}

