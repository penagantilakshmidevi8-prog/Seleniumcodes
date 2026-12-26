import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class SaucedemoNativeTest {

        WebDriver driver;
    @BeforeMethod
        public void setup() {
            

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*", "--incognito", "--window-size=1920,1080");

        driver = new ChromeDriver(options);
        
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://www.saucedemo.com/");
             driver.findElement(By.id("user-name")).sendKeys("standard_user");
             driver.findElement(By.id("password")).sendKeys("secret_sauce");
             driver.findElement(By.id("login-button")).click();

        }
        @Test
        public void validateloginAndTitle() {

           
            boolean visible = driver.findElement(By.className("inventory_item_name")).isDisplayed();
            Assert.assertTrue(visible, "Inventory item is not displayed after login");
        }

        @Test
        public void validateProductName() {
        
            SoftAssert softAssert = new SoftAssert();
            String firstItemName = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).getText();
            softAssert.assertEquals(firstItemName, "Sauce Labs Backpack", "Product name is Incorrect!");
            softAssert.assertAll();
        }
    @AfterMethod
    public void tearDown() {
            driver.quit();
        }

}

