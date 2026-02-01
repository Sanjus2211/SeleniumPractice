package Day22;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoTest {

	public static void main(String[] args) {
		WebDriver driver = new  ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		//Hyperlink & partiallink
		//driver.findElement(By.linkText("Monitors")).click();
		//driver.findElement(By.partialLinkText("Moni")).click();
		
		
		//ClassName 
		//List<WebElement> headerlinks = driver.findElements(By.className("list-group-item"));
		//System.out.println(headerlinks.size());
		
		//TagName
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println("image size: " +images.size());
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("link size: " +links.size());
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("watch for men");
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		//ClASSnAME
		List<WebElement> headerlinks = driver.findElements(By.className("nav-div"));
		System.out.println(headerlinks.size());
		
		driver.findElement(By.id(null))

	} 

}
