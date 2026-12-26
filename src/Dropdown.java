import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://trytestingthis.netlify.app/");
		driver.manage().window().maximize();
		
		WebElement dropdown=driver.findElement(By.id("option"));
		
		Select sc=new Select(dropdown);
		//sc.selectByValue("option 3");
		sc.selectByIndex(2);
		Thread.sleep(4000);
		driver.quit();
		
		
		

	}

}
