package TesetnG;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class fblognempswd {
	WebDriver driver;
	    @BeforeClass
	    public void setUp() {
	        // Set path to your ChromeDriver if not in system PATH
	        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }

	    @Test
	    public void testFacebookLogin() throws InterruptedException {
	        driver.get("https://www.facebook.com/");

	        WebElement emailField = driver.findElement(By.id("email"));
	        WebElement passwordField = driver.findElement(By.id("pass"));
	        WebElement loginButton = driver.findElement(By.name("login"));

	       
	        emailField.sendKeys("your_test_email@facebook.com");
	        passwordField.sendKeys("your_test_password");
	        loginButton.click();

	        // Wait for login to process (ideally use WebDriverWait)
	        Thread.sleep(5000);

	    }

	    @AfterClass
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}

}
