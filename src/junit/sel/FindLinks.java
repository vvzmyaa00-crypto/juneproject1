package junit.sel;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindLinks {
WebDriver driver;
String url="https://www.google.com";
@Before
public void envsetup() {
	driver=new ChromeDriver();
	driver.get(url);
}
@Test
public void linkVerification() {
	List<WebElement>li=driver.findElements(By.tagName("a"));
	System.out.println("Count="+li.size());
	
	for(WebElement tags:li) {
		String links=tags.getAttribute("href");
		String Text=tags.getText();
		System.out.println(Text+"==>\t"+links);
		
	}
}
}
