package basic.sel;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxDriverLogLevel;

public class Multipledriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		
		FirefoxDriver driver1=new FirefoxDriver();
		driver1.get("https://www.flipkart.com/");

		EdgeDriver driver2=new EdgeDriver();
		driver1.get("https://www.Myntra.com/");
	}

}
