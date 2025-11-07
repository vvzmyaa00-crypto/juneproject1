package TestnG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpload {
	WebDriver driver;
	String url="https://demo.guru99.com/test/upload/";
	
	@BeforeTest
	public void envSetup() {
		driver=new ChromeDriver();
		
	}
	@BeforeMethod
	public void urlSetup() {
		driver.get(url);
		 driver.manage().window().maximize();
		
	}
	@Test
	public void fileUpload() throws InterruptedException {
		 WebElement upload = driver.findElement(By.id("uploadfile_0"));
		 upload.sendKeys("C:\\Users\\hp\\Documents\\FACEBOOK SCENARIO.txt");
		 Thread.sleep(3000);
		 WebElement checkbox=driver.findElement(By.xpath("//*[@id='terms']"));
		 checkbox.click();
		 WebElement submitfile=driver.findElement(By.xpath("//button[@id='submitbutton']"));
		 submitfile.click();

		 
	}

}
