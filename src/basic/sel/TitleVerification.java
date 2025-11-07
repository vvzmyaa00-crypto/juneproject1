package basic.sel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		
		//TITLE VERIFICATION
		String actualresult=driver.getTitle();
		String expectedresult="Google";
		
		//then using compare(equal)
		
		if(expectedresult.equalsIgnoreCase(actualresult)) {
			System.out.println("pass");
		}
		else {
			System.out.println("Fail");
		}
	}

}
