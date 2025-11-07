package TestnG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class Amazonamzn {
		WebDriver driver;
	    String url = "https://www.amazon.in/";

	    @BeforeTest
	    @Parameters("browser")
	    public void setup(String browser) {

	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();

	        } 
	        else if (browser.equalsIgnoreCase("edge")) {
	            driver = new EdgeDriver();

	        } 
	        else if (browser.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();

	         
	        }
	        driver.manage().window().maximize();

	    }

	    @Test
	    public void AmazonPage() {
	        driver.get(url);
	        
	    }
	    @Test
	    public void openAmazonAndSearchMobile() throws InterruptedException {
	        driver.get(url);
	        Thread.sleep(3000); // wait for page to load

	        // Locate the search box and type "mobile"
	        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
	        searchBox.sendKeys("mobile");

	        // Click the search button
	        WebElement searchButton = driver.findElement(By.id("nav-search-submit-button"));
	        searchButton.click();

	        System.out.println("Search for 'mobile' executed successfully.");
	    }
	    @Test(priority=-2)
	    public void openAmazonTodaysDeal() throws InterruptedException {
	        driver.get(url);
	        Thread.sleep(3000);

	        // Click on "Today's Deals" link
	        WebElement todaysDeal = driver.findElement(By.linkText("Today's Deals"));
	        todaysDeal.click();

	        System.out.println("Navigated to Today's Deals page successfully.");
	        Thread.sleep(3000);
	   
	    }
	    
	    @Test(priority=-3)
	    
	    public void openAmazonSignInPageAndEnterEmail() throws InterruptedException {
	        driver.get(url);
	        Thread.sleep(3000);

	        // Click on "Sign In" link (top-right corner)
	        WebElement signIn = driver.findElement(By.id("nav-link-accountList"));
	        signIn.click();

	        System.out.println("Navigated to Amazon Sign-In page.");

	        Thread.sleep(3000);

	        // Enter email or mobile number
	        WebElement emailField = driver.findElement(By.id("ap_email"));
	        emailField.sendKeys("90876");

	        // Click Continue button
	        WebElement continueButton = driver.findElement(By.id("continue"));
	        continueButton.click();

	        System.out.println("Entered email/mobile and clicked Continue.");
	        Thread.sleep(3000);

	    }
	    @AfterTest
	    public void closeBrowser() {
	        if (driver != null) {
	            driver.quit();
	            System.out.println("Browser closed successfully.");
	        }
	    }
	
}

