package junit.sel;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RedffMail {
	    WebDriver driver;

	    @Before
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	    }

	    @Test
	    public void selectCountryAndCity() throws InterruptedException {
	        // Select country
	        WebElement country = driver.findElement(By.name("country"));
	        Select s8 = new Select(country);
	        s8.selectByVisibleText("India");

	        Thread.sleep(2000);

	        // Select city
	        WebElement cityDropdown = driver.findElement(By.name("city"));
	        Select citySelect = new Select(cityDropdown);
	        citySelect.selectByVisibleText("Goa");

	        Thread.sleep(2000);
	    }

	    @After
	    public void closeBrowser() {
	        driver.quit();
	    }
	}


