package junit.sel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class Rediffregfull {

		
		    WebDriver driver;

		    @BeforeTest
		    public void setup() {
		        // Launch Chrome Browser
		        driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open Rediff Registration Page
		        driver.get("https://register.rediff.com/register/register.php?FormName=user_detail");
		        System.out.println("Rediff Registration page opened.");
		    }

		    @Test
		    public void fillRegistrationForm() throws InterruptedException {

		        // ✅ 1. Full Name
		        driver.findElement(By.xpath("//input[@name='namec6f4b7b2']")).sendKeys("vzmya Tester");

		        // ✅ 2. Choose Rediffmail ID
		        driver.findElement(By.xpath("//input[@name='loginc6f4b7b2']")).sendKeys("vz000123");

		        // ✅ 3. Password
		        driver.findElement(By.xpath("//input[@name='passc6f4b7b2']")).sendKeys("Test@123");

		        // ✅ 4. Retype Password
		        driver.findElement(By.xpath("//input[@name='repassc6f4b7b2']")).sendKeys("Test@123");

		        // ✅ 5. Alternate Email
		        driver.findElement(By.xpath("//input[@name='altemailc6f4b7b2']")).sendKeys("sameehana.alt@gmail.com");

		        // ✅ 6. Mobile No.
		        driver.findElement(By.xpath("//input[@name='mobno']")).sendKeys("9876543210");

		        // ✅ 7. Gender
		        WebElement femaleRadio = driver.findElement(By.xpath("//input[@value='f']"));
		        femaleRadio.click();

		        // ✅ 8. Date of Birth (Day, Month, Year)
		        Select day = new Select(driver.findElement(By.xpath("//select[@name='DOB_Dayc6f4b7b2']")));
		        day.selectByVisibleText("10");

		        Select month = new Select(driver.findElement(By.xpath("//select[@name='DOB_Monthc6f4b7b2']")));
		        month.selectByVisibleText("JUN");

		        Select year = new Select(driver.findElement(By.xpath("//select[@name='DOB_Yearc6f4b7b2']")));
		        year.selectByVisibleText("2000");

		        // ✅ 9. Country
		        Select country = new Select(driver.findElement(By.xpath("//select[@name='country']")));
		        country.selectByVisibleText("India");

		        Thread.sleep(1000);

		        // ✅ 10. City
		        Select city = new Select(driver.findElement(By.xpath("//select[@name='city']")));
		        city.selectByVisibleText("Kozhikode");

		        Thread.sleep(1000);

		        // ✅ 11. Click on Submit button (Go)
		        WebElement submitBtn = driver.findElement(By.xpath("//input[@type='submit']"));
		        submitBtn.click();

		        System.out.println("Form filled and submitted successfully!");
		    }

		    @AfterTest
		    public void tearDown() throws InterruptedException {
		        Thread.sleep(2000);
		        driver.quit();
		        System.out.println("Browser closed successfully.");
		    }
		}

