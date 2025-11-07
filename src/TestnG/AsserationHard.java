package TestnG;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

public class AsserationHard {
	WebDriver driver;
	String url="https://www.google.com";
	
	@BeforeTest
	public void envSetup() {
		driver=new ChromeDriver();
		driver.get(url);
	}
		
@org.testng.annotations.Test
	public void Test() {
		String expectation="google";
		String actual=driver.getTitle();
		System.out.println("Actual Result= "+actual);
		Assert.assertEquals(actual,"google");
		
	}

}
