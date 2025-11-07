package TestnG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Droppable {

	@Test
	public class DragAndDropDemo {
	    WebDriver driver;

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demoqa.com/droppable");
	    }
	
	
	        @Test
	        public void dragAndDropExample() {
	            Actions act = new Actions(driver);
	            
	            WebElement dragme = driver.findElement(By.xpath("//div[@id='draggable']"));
	            WebElement Drophere = driver.findElement(By.xpath("impleDropContainer']//div[@id='droppable']"));
	            
	
	            Actions act1=new Actions(driver);
	            act1.dragAndDrop(dragme,Drophere).perform();

	            String actual=driver.findElement(By.xpath("//*[id=\"droppable\"]")).getText();
	            System.out.println(actual);
	            String expt="Dropped!";
	            if(expt.equalsIgnoreCase(actual)) {
	            	System.out.println("pass");
	            }
	            else {
	            	System.out.println("fail");            
	            }
	        }
	}
}
	      