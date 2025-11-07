package junit.sel;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleTask {
	
	WebDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com");}
	
		
		@Test
		public void titleVerification() {
			String title=driver.getTitle();
			System.out.println("title");
			if(title.equalsIgnoreCase("google")) {
				System.out.println("Pass Title Verified");
			}
			else {
				System.out.println("Fail Title is not same");
			}
			}
		
		
	@Test
	public void contentSearch() {
		String src=driver.getPageSource();
		String content="Google";
		if(src.contains(content)) {
         System.out.println("PASS content is present");
		}
         
  else {
         System.out.println("FAIL content is absent");
     }
 }

 @After
 public void main() {
	 driver.close();
     //driver.quit();
 }
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

