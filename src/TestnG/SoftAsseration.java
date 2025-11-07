package TestnG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

public class SoftAsseration {
	WebDriver driver;
	String url="https://www.google.com";
	
	@BeforeTest
	public void envSetup() {
		driver=new ChromeDriver();
		driver.get(url);
	}
	@org.testng.annotations.Test
	public void Test() {
		 String expectedTitle = "Google";
	        String actualTitle = driver.getTitle();
	        System.out.println("Actual Title: " + actualTitle);
	        
	        if (actualTitle.equalsIgnoreCase("google")) {
	            System.out.println("PASS");
	            
	        } else {
	        	
	            System.out.println("FAIL");
	        }

	        driver.quit(); 
	    }

	    

	       
		
	}

