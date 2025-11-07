package TestnG;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTesting {
	WebDriver driver;
	String url="https://www.google.com";
	
	@BeforeTest
	@Parameters("browser")
	public void browserSetup(String Browser) {
		if(Browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			
		}
		else if(Browser.equalsIgnoreCase("Edge")) {
			driver=new EdgeDriver();
		}
		else if(Browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
	}
	@Test
	public void googlePageLoad() {
		driver.get(url);
        System.out.println("Page title: " + driver.getTitle());

	}

}
