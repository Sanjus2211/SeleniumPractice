package Day22;


	
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;

	public class BypassCloudflare {
	    public static void main(String[] args) {
	        System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");

	        ChromeOptions options = new ChromeOptions();
	        // Path to a Chrome user-data-dir that contains a logged-in profile
	        options.addArguments("user-data-dir=/home/youruser/.config/google-chrome/ProfileForAutomation");
	        // Optionally choose a specific profile:
	        // options.addArguments("profile-directory=Default");

	        WebDriver driver = new ChromeDriver(options);
	        try {
	            driver.get("https://staging.example.com/dashboard");
	            System.out.println("Current URL: " + driver.getCurrentUrl());
	            // interact as an already-authenticated user
	        } finally {
	            driver.quit();
	        }
	    }
	}



