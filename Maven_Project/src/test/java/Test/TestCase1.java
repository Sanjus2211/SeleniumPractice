package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestCase1 {
	
	/*
	 1. open Chrome browser
	 2.Launch url
	 3.Validate title field
	 4.Close browser
	 
	 */

	public static void main(String[] args) {
		
		// 1. Open browser
		// ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new EdgeDriver();
		
		//2.launch url
	   driver.get("https://ultimateqa.com/automation");
	   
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
		
	   //close browser
	  // driver.close();

	}

}
