package Day34;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();	
		//	driver.get("https://www.opencart.com/index.php?route=cms/demo");
			driver.get("https://jqueryui.com/datepicker/");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			//Switch to iframe
			driver.switchTo().frame(0);
			
			// Method 1 select date by sending sendkeys
			// driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("12/11/1999");
			
			//Method 2
			
			

	}

}
