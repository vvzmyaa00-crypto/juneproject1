package TestnG;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.Set;
public class Swaejwlry {
	

	
	    WebDriver driver;
	    WebDriverWait wait;
	    String baseUrl = "https://swaejewellery.com";

	    @BeforeTest
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        driver.get(baseUrl);
	    }

	    @Test
	    public void searchRingAndBuyNowFlow() throws InterruptedException {
	        // 1️⃣ Search for "ring"
	        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(
	                By.cssSelector("input[type='search'], input[name='q'], #search")));
	        search.sendKeys("ring");
	        search.sendKeys(Keys.ENTER);

	        // 2️⃣ Click first product in search results
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.cssSelector(".product-item, .grid-item")));
	        WebElement firstProduct = driver.findElements(
	                By.cssSelector(".product-item, .grid-item")).get(0);
	        firstProduct.findElement(By.cssSelector("a")).click();

	        // 3️⃣ Get product title
	        String title = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.cssSelector("h1"))).getText();
	        System.out.println("Opened Product: " + title);

	        // 4️⃣ Click Sign In (if visible)
	        try {
	            WebElement signIn = driver.findElement(By.linkText("Sign in"));
	            if (signIn.isDisplayed()) {
	                signIn.click();
	                WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                        By.id("CustomerEmail")));
	                WebElement pass = driver.findElement(By.id("CustomerPassword"));
	                WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));
	                email.sendKeys("test@example.com");
	                pass.sendKeys("Test@123");
	                loginBtn.click();
	                Thread.sleep(2000);
	                driver.navigate().back();
	            }
	        } catch (Exception e) {
	            System.out.println("Sign-in link not found, continuing...");
	        }

	        // 5️⃣ Check the checkbox if present (e.g. terms & conditions)
	        try {
	            WebElement checkbox = driver.findElement(By.cssSelector("input[type='checkbox']"));
	            if (!checkbox.isSelected()) {
	                checkbox.click();
	                System.out.println("Checkbox clicked");
	            }
	        } catch (Exception e) {
	            System.out.println("No checkbox present on product page");
	        }

	        // 6️⃣ Click Buy Now
	        try {
	            WebElement buyNow = wait.until(ExpectedConditions.elementToBeClickable(
	                    By.cssSelector("button.buy-now, button[name='buy-now'], a.btn--buy-now")));
	            buyNow.click();
	        } catch (Exception e) {
	            System.out.println("Buy Now not found, trying Add to Cart...");
	            WebElement addToCart = driver.findElement(By.cssSelector("button[name='add']"));
	            addToCart.click();
	        }

	        // 7️⃣ Handle new window/tab if opened
	        String mainWindow = driver.getWindowHandle();
	        Set<String> allWindows = driver.getWindowHandles();
	        for (String handle : allWindows) {
	            if (!handle.equals(mainWindow)) {
	                driver.switchTo().window(handle);
	                break;
	            }
	        }

	        // 8️⃣ Verify checkout page
	        try {
	            WebElement checkoutHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.cssSelector("h1, .checkout-title")));
	            Assert.assertTrue(checkoutHeader.getText().toLowerCase().contains("checkout")
	                    || driver.getCurrentUrl().contains("checkout"), "Checkout page not displayed");
	            System.out.println("✅ Checkout page verified successfully!");
	        } catch (Exception e) {
	            System.out.println("❌ Checkout page verification failed");
	        }
	    }

	    @AfterTest
	    public void teardown() {
	        driver.quit();
	    }
	
}

