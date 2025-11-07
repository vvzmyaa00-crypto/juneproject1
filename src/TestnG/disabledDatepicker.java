package TestnG;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class disabledDatepicker {
	WebDriver driver;
	String url="https://demo.automationtesting.in/Datepicker.html";
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void urlSetup() {
		driver.get(url);
		 driver.manage().window().maximize();
	}
	@Test
	public void selectDateUsingJS() throws InterruptedException {
        // Locate the disabled datepicker (first one)
        By dateLocator = By.id("datepicker1");

        // Use JavaScript to remove readonly/disabled attribute
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.getElementById('datepicker1').removeAttribute('readonly');");

        // Now you can send date using sendKeys
        driver.findElement(dateLocator).sendKeys("10/09/2025");

        Thread.sleep(2000); 
    }
}
