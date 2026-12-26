import java.io.File;

import java.io.IOException;

import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.OutputType;

import org.openqa.selenium.TakesScreenshot;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

	public class Tabledemo {
	
		public static void main(String[] args) throws IOException {
	
	
			WebDriver driver = new ChromeDriver();
	
			driver.get("https://www.w3schools.com/html/html_tables.asp");
	
			List<WebElement> headers = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr[1]/th"));
	
			for (WebElement header: headers)
	
			{
	
				System.out.println(header.getText() + "|");
	
			}
	
			System.out.println ("----------Reading values from Table Rows--------");
	
			List<WebElement> rows = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr"));
	
			for (int i =0 ; i < rows.size(); i ++)
	
			{
	
				List<WebElement> cols = rows.get(i).findElements(By.tagName("td"));
	
				for (WebElement col: cols) {
	
					System.out.print(col.getText() + "|");
	
				}
	
				System.out.println();
	
			}
	
			TakesScreenshot ts = (TakesScreenshot) driver;
	
			File srcFile = ts.getScreenshotAs(OutputType.FILE);
	
			Files.copy(srcFile, new File("C:\\Users\\laksh\\Desktop\\test.png"));
	
	}
	
	}