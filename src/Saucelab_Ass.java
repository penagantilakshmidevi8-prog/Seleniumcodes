import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Saucelab_Ass {
	
	public static void main(String args[]) throws InterruptedException {
		
	WebDriver driver=new ChromeDriver();
	
	driver.get("https://www.saucedemo.com/");
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	driver.findElement(By.cssSelector("input[id*='pass']")).sendKeys("secret_sauce");
	driver.findElement(By.xpath("//input[@id='login-button']")).click();
	String product=driver.findElement(By.xpath("//div[normalize-space()='Sauce Labs Backpack']")).getText();
	driver.manage().window().maximize();
	System.out.println("the text of the product:"+product);
	driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
	Thread.sleep(4000);
	driver.findElement(By.id("shopping_cart_container")).click();
	Thread.sleep(5000);
	String productext1=driver.findElement(By.xpath("//div[@class='inventory_item_name']")).getText();
	boolean productName=product.equals(productext1);
	System.out.println(productName);
	Thread.sleep(3000);
	driver.findElement(By.id("checkout")).click();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("david");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.findElement(By.xpath("//*[@id=\"last-name\"]")).sendKeys("monser");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	//Actions actions = new Actions(driver);
	//actions.scrollByAmount(0,50).perform();
	driver.findElement(By.id("continue")).click();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.findElement(By.id("finish")).click();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	String text = driver.findElement(By.className("complete-header")).getText();
	System.out.println(text);
	driver.quit();
	}
}