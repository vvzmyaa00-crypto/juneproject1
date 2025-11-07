package TestnG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v138.indexeddb.model.Key;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionclass {

	WebDriver driver;
	
	@BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://register.rediff.com/register/register.php");
    }
	  @Test
	    public void enterFullNameUsingActions() {
	        
	        WebElement fullName = driver.findElement(By.xpath("//input[(@name='name2926e6c3')]"));
	        fullName.sendKeys("Vismaya");
	        Actions act = new Actions(driver);
	        act.keyDown(fullName,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
	        act.keyDown(fullName,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
	     
	        WebElement id=driver.findElement(By.xpath("//input[@id='login2926e6c3')]"));
	        act.keyDown(id,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
	       act.build().perform();
	  }
	    }

