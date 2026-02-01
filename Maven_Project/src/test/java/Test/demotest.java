package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class demotest {

public static void main(String[] args) {
		
		// 1. Open browser
		// ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		
		//2.launch url
	   driver.get("https://demo.opencart.com/");
	   
	   //3.Verify the title is "Your Store"
	   String act_title = driver.getTitle();
	   if (act_title.equals("Automation Practice - Ultimate QA"))
	   {
		   System.out.println("Test case passed");
	   }
	   else
	   {
		   System.out.println("Test case failed");
	   }

	}

}
