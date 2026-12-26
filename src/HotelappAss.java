import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HotelappAss {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.findElement(By.id("username")).sendKeys("flmtesting2026");
		driver.findElement(By.id("password")).sendKeys("12345678");
		driver.findElement(By.id("login")).click();
		
		Thread.sleep(4000);
		
		WebElement dropdown=driver.findElement(By.id("location"));
		Select sc=new Select(dropdown);
		sc.selectByValue("London");
		Thread.sleep(2000);
		
		WebElement Hdropdown=driver.findElement(By.id("hotels"));
		Select Sc=new Select(Hdropdown);
		Sc.selectByIndex(2);
		Thread.sleep(2000);
		
		WebElement Rdropdown=driver.findElement(By.id("room_type"));
		Select SC=new Select(Rdropdown);
		SC.selectByVisibleText("Double");
		Thread.sleep(2000);
		
		WebElement Ndropdown=driver.findElement(By.id("room_nos"));
		Select Room=new Select(Ndropdown);
		Room.selectByIndex(4);
		Thread.sleep(2000);
		
		WebElement Indate=driver.findElement(By.id("datepick_in"));
	    Indate.clear();
	    Indate.sendKeys("20/12/2026");
		Thread.sleep(2000);
		
		WebElement outdate=driver.findElement(By.id("datepick_out"));
		outdate.clear();
		outdate.sendKeys("22/12/2026");
		Thread.sleep(2000);
		
		WebElement Adultdropdown=driver.findElement(By.id("adult_room"));
		Select Aroom=new Select(Adultdropdown);
		Aroom.selectByIndex(3);
		Thread.sleep(2000);
		
		WebElement Childroom=driver.findElement(By.id("child_room"));
		Select Chroom=new Select(Childroom);
		Chroom.selectByValue("1");
		Thread.sleep(2000);
		
		driver.findElement(By.id("Submit")).click();
		
		WebElement checkbox= driver.findElement(By.id("radiobutton_0"));
	    checkbox.click();
	    Thread.sleep(5000);
	    
	    if(checkbox.isSelected());
	    {
	    	checkbox.click();
	    }
	    Thread.sleep(2000);
	    driver.findElement(By.id("continue")).click();
	    Thread.sleep(3000);
	    
	    driver.findElement(By.id("first_name")).sendKeys("John");
	    driver.findElement(By.id("last_name")).sendKeys("David");
	    driver.findElement(By.id("address")).sendKeys("Bangalore city,pincode:533445,Area:Epipzone");
	    driver.findElement(By.id("cc_num")).sendKeys("4508750015741019");
	    
	    WebElement Creditcard=driver.findElement(By.id("cc_type"));
	    Select Card=new Select(Creditcard);
	    Card.selectByValue("VISA");
	    Thread.sleep(2000);
	    
	    WebElement Month=driver.findElement(By.id("cc_exp_month"));
	    Select month=new Select(Month);
	    month.selectByIndex(4);
	    Thread.sleep(2000);
	    WebElement Year=driver.findElement(By.id("cc_exp_year"));
	    Select year=new Select(Year);
	    year.selectByValue("2029");
	    Thread.sleep(2000);
	    
	    driver.findElement(By.id("cc_cvv")).sendKeys("675");
	    driver.findElement(By.id("book_now")).click();
	    Thread.sleep(5000);
	    WebElement Ordernum=driver.findElement(By.id("order_no"));
	    String Ordernum1 = Ordernum.getAttribute("value");
	    System.out.println("The Order num:"+Ordernum1);
	    Thread.sleep(2000);
	    driver.findElement(By.id("logout"));
	    Thread.sleep(3000);
	    driver.quit();
	    }
}
