package junit.sel;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;



import org.junit.Before;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {
WebDriver driver;
String url="https://www.luminartechnolab.com";

@Before
public void envsetup() {
	driver=new ChromeDriver();
	driver.get(url);
	driver.manage().window().maximize();
}
public void brokenLinks2() {
	List<WebElement>li=driver.findElements(By.tagName("a"));
System.out.println("Total number of links:"+li.size());
for(WebElement data:li) {
	String links=data.getAttribute("href");
	String linkText=data.getText();
	System.out.println(linkText+"\t"+links);
	
	verify(links);//method name.function with parameter
}
}
public void verify(String u) {
	// TODO Auto-generated method stub
	try {
	URL ul=new URL(u);
	HttpURLConnection con=(HttpURLConnection)ul.openConnection();
	con.setConnectTimeout(3000);
	con.connect();

	if(con.getResponseCode()==200) {
		System.out.println("Valid="+u);
	}
	else {
		System.out.println("invalid="+u);
	}
	}
	catch(Exception e) {
		System.out.println(e);
	}


}

}


	
	




