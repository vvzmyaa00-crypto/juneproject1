package junit.sel;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public abstract  class alertbox {
WebDriver driver;

@Before
public void envsetup() {
	driver=new ChromeDriver();
	driver.get("file:///C:/Users/hp/Desktop/auto1/alert.html");
}

public void alertboxhandle() {
driver.findElement(By.xpath("/html/body/input[1]")).click();
Alert a=driver.switchTo().alert();
String alerttext=a.getText();

if(alerttext.equals("Hello ! I am an alert box")) {
	System.out.println("pass");
}
else {
	System.out.println("Fail");
}
a.accept();
//first name
driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("vismaya");
//last name
driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("m");
//button
driver.findElement(By.xpath("/html/body/input[4]")).click();
}

}

