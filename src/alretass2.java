import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class alretass2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
        WebDriver driver=new FirefoxDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		
		driver.switchTo().alert();
		
		System.out.println("Text inside alert:"+driver.switchTo().alert().getText());
		
		String text="lets learn Javascript";
		
		driver.switchTo().alert().sendKeys(text);
		
		System.out.println("entered text in field:"+ text );
	
		Thread.sleep(3000);
		
		driver.switchTo().alert().accept();
		
		//driver.switchTo().alert().sendKeys("lets learn javascript");
		//driver.switchTo().alert().dismiss();
	}

}
