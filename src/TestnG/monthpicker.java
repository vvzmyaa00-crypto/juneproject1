package TestnG;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;


public class monthpicker {

	

	 WebDriver driver;
	String url = "https://demo.automationtesting.in/Datepicker.html";

	@BeforeTest
	public void setUp() {
	    driver = new ChromeDriver();
	}

	@BeforeMethod
	public void urlSetup() {
	    driver.get(url);
	    driver.manage().window().maximize();
	}

	@Test
	public void test() throws InterruptedException {
		driver.findElement(By.xpath("/html/body/selection/div[1]/div/div/form/div[2]/div[2]/img")).click();
		
		while(true){
			String monthtext=driver.findElement(By.xpath("//div[@class='ui-datepicker-title']")).getText();
			System.out.println(monthtext);
			if(monthtext.equals("November 2025")) {
				Thread.sleep(3000);
				break;
			}
			else {
				driver.findElement(By.xpath("//*id=\"ui-datepicker-div\"]div/a[2]")).click();
				
			}
		}
		List<WebElement> datelist=driver.findElements(By.xpath("//*[@id='ui-datepicker-div']//table//tbody//td/a"));
				for(WebElement dateElement:datelist) {
					String date=dateElement.getText();
					if(date.equals("8")) {
						dateElement.click();
				
			}
			
		}
	}
}