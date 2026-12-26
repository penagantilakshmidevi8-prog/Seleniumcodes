import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class MutliTabdemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com");
		String firstTab=driver.getWindowHandle();
		System.out.println("First Tab Address:"+firstTab);
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.saucedemo.com/");
		String SecondTab=driver.getWindowHandle();
		System.out.println("second Tab Address:"+SecondTab);
		
		Thread.sleep(4000);
		
		driver.switchTo().window(firstTab);
		
		
		

	}

}
