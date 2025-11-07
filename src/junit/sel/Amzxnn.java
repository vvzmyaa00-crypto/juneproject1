package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amzxnn {
	WebDriver driver;
	String url="https://www.amazon.in";
	
	@Before
	public void envsetup() {
		driver=new ChromeDriver();
		driver.get(url);
	}
@Test
public void electronicsLinkselect()throws InterruptedException{
	Thread.sleep(1000);
	driver.findElement(By.xpath("//*[@id='nav-xshop']/ul/li[8]/div/a")).click();
}
}
