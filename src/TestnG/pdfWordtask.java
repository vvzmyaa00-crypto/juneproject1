package TestnG;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class pdfWordtask {
	WebDriver driver;
	String url="https://www.ilovepdf.com/pdf_to_word";
	
	@BeforeTest
	public void envSetup() {
		driver=new ChromeDriver();
		
	}
	@BeforeMethod
	public void urlSetup() {
		driver.get(url);
		 driver.manage().window().maximize();
	}
	@Test
	public void wordfileupload() throws InterruptedException, AWTException {
		WebElement wordupload=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		wordupload.click();
		Thread.sleep(3000);
		fileuploadCode("C:\\Users\\hp\\Downloads\\original_resume.pdf");

	}
	
	public void fileuploadCode(String file) throws AWTException {
		StringSelection strselection=new StringSelection(file);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strselection, null);
		Robot robot=new Robot();
		
		robot.delay(3000);
		
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		
		robot.keyRelease(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}
	
	
	
	
	}

