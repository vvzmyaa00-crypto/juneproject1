package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v138.indexeddb.model.Key;

public class GoogleSearch {
	WebDriver driver;
	String url="https://www.google.com";
	
	@Before
	public void envsetup() {
		driver=new ChromeDriver();
		driver.get(url);
		}
	@Test
	public void googlesearch() {
		//driver.findElement(By.name("q")).sendKeys("books");
		//driver.findElement(By.name("btnk")).click();
		
	//way 1	
		WebElement search=driver.findElement(By.name("q"));
		search.sendKeys("books");
		search.submit();
	}
	//way 2
@Test
public void googlesearch2() {
	WebElement search=driver.findElement(By.name("q"));
	search.sendKeys("books",Keys.ENTER);
}

//way 3
public void googlesearch3() {
driver.findElement(By.name("q")).sendKeys("books",Keys.ENTER);
}
}