package baseclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Parameters;   // ✅ Import this

public class base {
	
		protected WebDriver driver;

	    @Parameters("browser")   // ✅ This annotation is required

		@BeforeMethod
	    public void setup(String browser) {
	        System.out.println("Setup method running in Thread ID: " + Thread.currentThread().getId() + " on browser: " + browser);

	        if(browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        } else if(browser.equalsIgnoreCase("firefox")) {
	            driver = new FirefoxDriver();
	        } else {
	            throw new IllegalArgumentException("Browser not supported: " + browser);
	        }

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	        driver.get("https://www.saucedemo.com/");
	    }
		
		@AfterMethod
		 public void close() {
	        driver.quit();  // ✅ Quit driver for this thread
		 }


}
