package Day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test2 {

	public static void main(String[] args) {
	//Launch Browser
	WebDriver driver = new  ChromeDriver(); 
	driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();    //maximize
	
	//locator - id
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("watch for men");
	driver.findElement(By.id("nav-search-submit-button")).click();
	
	//link text
	driver.findElement(By.linkText("Sell")).click();
	
	//Partial link
	driver.findElement(By.partialLinkText("Bestsell")).click();


	}

}
