package TestnG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ebay {
WebDriver driver;

@BeforeTest
public void setup() {
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.ebay.com/");
}

@Test
public void ebaydragdrp() {
    Actions act = new Actions(driver);
}
}
