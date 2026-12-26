import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class alertdemoass1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new FirefoxDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		
		driver.switchTo().alert();
		
		System.out.println("Text inside alert:"+driver.switchTo().alert().getText());
		
		
		Thread.sleep(3000);
		
		//driver.switchTo().alert().accept();
		
		driver.switchTo().alert().dismiss();
		
		driver.quit();
		
	}

}
