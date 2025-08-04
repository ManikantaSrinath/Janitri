package LoginTest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BestTest {
	
	
	protected WebDriver Driver;
	@BeforeMethod
	public void Base() {
		
//		  System.setProperty("webdriver.chrome.driver", "path_to_chromedriver");
//
//	        // Handle notification permission
//	        ChromeOptions options = new ChromeOptions();
//	        Map<String, Object> prefs = new HashMap<>();
//	        prefs.put("profile.default_content_setting_values.notifications", 1); // 1=Allow, 2=Block
//	        options.setExperimentalOption("prefs", prefs);
//
//	        options.addArguments("--disable-notifications");
//	        options.addArguments("--remote-allow-origins=*");

		Driver = new ChromeDriver();
		Driver.get("https://dev-dash.janitri.in/");
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		
	}
	@AfterMethod
	public void teardown() {
		Driver.quit();
		
	}
}
