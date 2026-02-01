package Day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver; 

public class CSS_Selector {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver(); 
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		//driver.findElement(By.cssSelector("button.a-button-text")).click();
		
		
		//tag id tag#id
	/*	driver.findElement(By.cssSelector("a#nav-hamburger-menu")).click();
		driver.findElement(By.cssSelector("#nav-hamburger-menu")).click();		// a is tag for id to select a all button*/
		
		//tag class  tag.classname
		// driver.findElement(By.cssSelector("span.hm-icon-label")).click();
		//driver.findElement(By.cssSelector(".hm-icon-label")).click();      span is a tag for classname
		
		//tag attribute   tag[attribute="Value"]
		//driver.findElement(By.cssSelector("input[placeholder='Search Amazon.in']")).sendKeys("Watches");
		
		//tag class attribute   tag.class(attribute="value)
	//	driver.findElement(By.cssSelector("input[id=\"twotabsearchtextbox\"]")).sendKeys("Watches");   //3
//		driver.findElement(By.cssSelector(".hm-icon-label")).click();   //2
		
		driver.findElement(By.cssSelector("input.nav-input[id='twotabsearchtextbox']")).sendKeys("Watches for men");
		//driver.findElement(By.cssSelector("input.nav-input[id=\"nav-search-submit-button\"]")).click();
		//driver.findElement(By.cssSelector(".hm-icon")).click();
		
	}

}
