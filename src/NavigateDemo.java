import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class NavigateDemo{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	WebDriver driver=new FirefoxDriver();
	
	driver.get("https://www.saucedemo.com/");
	
	System.out.println("Current URL"+driver.getCurrentUrl());
	
	driver.navigate().to("https://www.gmail.com");
	
	System.out.println("Current Heading"+driver.getTitle());
	
	driver.navigate().back();
	
	Thread.sleep(4000);
	
	driver.navigate().refresh();
	
	driver.manage().window().maximize();
	
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	driver.findElement(By.id("password")).sendKeys("secret_sauce");
	driver.findElement(By.id("login-button")).click();
	Thread.sleep(6000);
	driver.quit();
	
	


	}

}
