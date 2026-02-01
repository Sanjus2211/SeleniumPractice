package Day24;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Xpath {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("button.a-button-text")).click();
		
		//Absoulue xpath
		
		driver.findElement(By.xpath("/html[1]/body[1]/div[1]/header[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[2]/div[1]/input[1]")).sendKeys("watches for men");   
		driver.findElement(By.xpath("/html[1]/body[1]/div[1]/header[1]/div[1]/div[1]/div[2]/div[1]/form[1]/div[3]/div[1]/span[1]/input[1]")).click();
		
		//Relative xpath
		//driver.findElement(By.xpath("//span[@class='hm-icon-label']")).click();
		//driver.findElement(By.xpath("//div[@aria-label='Close menu']")).click();
		driver.findElement(By.xpath("//img[@alt=\"Titan Karishma Analog Black Dial Men's Watch -NM1639SM02 / NL1639SM02\"]")).click();
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		//AND OR 
		driver.findElement(By.xpath("//*[@name='field-keywords'][@aria-label='Search Amazon.in'][@id='twotabsearchtextbox']")).clear();
		driver.findElement(By.xpath("//*[@name='field-keywords' and @aria-label='Search Amazon.in']")).sendKeys("T -Shirts");
		driver.findElement(By.xpath("//*[@name='field-keywords' or @aria-label='Search Amazon.in']")).clear();
		
		// inner text()
		//driver.findElement(By.xpath("//*[text()='Bestsellers']")).click();
		boolean display = driver.findElement(By.xpath("//*[text()='Bestsellers']")).isDisplayed();
		System.out.println(display);
		
		String value = driver.findElement(By.xpath("//*[text()='Bestsellers']")).getText();
		System.out.println(value);
		
		//Contains()
		
	//	driver.findElement(By.xpath("//input[contains(@id,'twotabsearchtextbox')]")).sendKeys("mobiles");
		driver.findElement(By.xpath("//input[contains(@id,'twotabsea')]")).sendKeys("mobiles");
		
		
		
		
	}	
	

}
