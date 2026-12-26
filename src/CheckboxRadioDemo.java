import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CheckboxRadioDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
	WebDriver driver =new FirefoxDriver();
	driver.navigate().to("https://demo.guru99.com/test/radio.html");
	
	WebElement opt1 = driver.findElement(By.id("vfb-7-1"));
	WebElement opt2 = driver.findElement(By.id("vfb-7-2"));
	WebElement opt3 = driver.findElement(By.id("vfb-7-3"));
	
	opt2.click();
	
	System.out.print("Radio button1: "+opt1.isSelected()); //--False
	System.out.print("Radio button1: "+opt2.isSelected()); //--True
	System.out.print("Radio button1: "+opt3.isSelected()); //--False
	
	Thread.sleep(3000);
	
	//Check boxes
	
	WebElement checkbox1 = driver.findElement(By.id("vfb-6-0"));
	WebElement checkbox2 = driver.findElement(By.id("vfb-6-1"));
	WebElement checkbox3 = driver.findElement(By.id("vfb-6-2"));
	
	checkbox1.click();
    checkbox3.click();
    
    Thread.sleep(4000);

    System.out.print("checkbox1 is selected: "+checkbox1.isSelected());
    System.out.print("checkbox2 is selected: "+checkbox2.isSelected());
    System.out.print("checkbox3 is selected: "+checkbox3.isSelected());
    
    if(checkbox1.isSelected());
    {
    	checkbox1.click();
    }
    
    Thread.sleep(4000);
    
    System.out.print("checkbox1 is selected or not : "+checkbox1.isSelected());
    System.out.print("checkbox2 is selected or not : "+checkbox2.isSelected());
    System.out.print("checkbox3 is selected or not : "+checkbox3.isSelected());
    
	}
}
