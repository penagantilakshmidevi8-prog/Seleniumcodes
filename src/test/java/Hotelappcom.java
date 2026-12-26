import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Hotelappcom {


        WebDriver driver;

        @BeforeMethod
        public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*", "--incognito", "--window-size=1920,1080");

        driver = new ChromeDriver(options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://adactinhotelapp.com/");

        }
        @Test
        public void validateValidLogin() {
        driver.findElement(By.id("username")).sendKeys("flmtesting2026");
		driver.findElement(By.id("password")).sendKeys("12345678");
		driver.findElement(By.id("login")).click();

        SoftAssert softAssert = new SoftAssert();
            String firstItemName = driver.findElement(By.xpath("//td[text()='Welcome to Adactin Group of Hotels']")).getText();
            softAssert.assertEquals(firstItemName, "Welcome to Adactin Group of Hotels", "Product name is Incorrect!");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            
        }

    @Test
        public void validateInvalidLogin() {
        driver.findElement(By.id("username")).sendKeys("flmtesting2024");
		driver.findElement(By.id("password")).sendKeys("12345676");
		driver.findElement(By.id("login")).click();

        boolean isErrorDisplayed = driver.findElement(By.className("auth_error")).isDisplayed();
        Assert.assertTrue(isErrorDisplayed, "Error message was not displayed for invalid data");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        }

    @AfterMethod      
	public void tearDown() {
            driver.quit();
        }
        
    }
