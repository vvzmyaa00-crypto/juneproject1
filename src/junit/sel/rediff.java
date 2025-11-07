package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class rediff {
	public class Rediffmail {
		WebDriver driver;
		String url="https://register.rediff.com/register/register.php?FormName=user_details";

		@Before
		public void envsetup() {
		driver=new ChromeDriver();
		driver.get(url);

		}
		@Test
		public void dropDownOption() {
		WebElement day=driver.findElement(By.xpath("//*[@name='DOB_Day67b797be']"));
		Select s=new Select(day);
		s.selectByVisibleText("07");
		
		WebElement month=driver.findElement(By.xpath("//*[@name='DOB_Month67b797be']"));
		Select s1=new Select(month);
		s.selectByVisibleText("april");
		
		WebElement year=driver.findElement(By.xpath("//*[@name='DOB_Year67b797be']"));
		Select s11=new Select(year);
		
}
	}
}
