package Day22;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ReuseChromeProfile {
    public static void main(String[] args) {
        // Path to chromedriver if needed:
        // System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();

        // Windows example (adjust path to your profile)
        //String userDataDir = "C:\\Users\\<YourUser>\\AppData\\Local\\Google\\Chrome\\User Data";

        // macOS example:
        // String userDataDir = "/Users/<youruser>/Library/Application Support/Google/Chrome";

        // Linux example:
        // String userDataDir = "/home/<youruser>/.config/google-chrome";

        String userDataDir1 = "C:\\Users\\dr1000tu\\AppData\\Local\\Google\\Chrome\\User Data\\Profile 17"; // << set yours
        options.addArguments("user-data-dir=" + userDataDir1);

        // If you want a specific profile (Profile 1, Default, etc.)
        options.addArguments("profile-directory=Default"); // or "Profile 1"

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://demo.opencart.com/");

        // Now the browser will use the existing Chrome profile (logged-in cookies preserved)
        // Do your automation here...
    }
}
