package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchtxt {
WebDriver driver;


@Before
public void envsetup() {
	driver=new ChromeDriver();
}
@Test
public void googlesearch() {
	driver.get("https://www.google.com");
	WebElement ele=driver.findElement(By.name("btnk"));
	String btn=ele.getAttribute("value");
	System.out.println("Button name:"+btn);
	
}

}