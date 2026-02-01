package Day22;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

 

public class LocatorsDemo {
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();	
	//	driver.get("https://www.opencart.com/index.php?route=cms/demo");
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		
		//name
		
		
     

		
	}

}
