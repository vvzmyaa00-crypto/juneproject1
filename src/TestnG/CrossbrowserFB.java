package TestnG;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossbrowserFB {
	WebDriver driver;
	String url="https://www.facebook.com";

	@BeforeTest
	@Parameters({"browser"})
	public void facebookLogin(String browser) {
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		
		}
		driver.manage().window().maximize();
	}
	@Test
	public void facebookLoginPage() {
		driver.get(url);
	}
	@AfterTest
	public void closebrowser() {
		if(driver !=null) {
			driver.quit();
			System.out.println("Browser closed successfully");
		}
	}
}
	

		