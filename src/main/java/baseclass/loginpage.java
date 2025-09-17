package baseclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpage {
	
	protected WebDriver driver;
	
	// Constructor
	public loginpage(WebDriver driver) {
		this.driver = driver;	
		
	
	}
	
	// Locators
	By usernamefield = By.id("user-name");
	By passwordfield = By.id("password");
	By clickbutton   = By.name("login-button");
	By dashboard =     By.xpath("//div[text()='Swag Labs']");
	By errormessage  = By.xpath("//h3[@data-test='error']");
	By blankfield    = By.xpath("//h3[text()='Epic sadface: Username is required']");

	
	// Actions
	public void username(String name) {
		driver.findElement(usernamefield).sendKeys(name);
	}

	public void password(String password) {
		driver.findElement(passwordfield).sendKeys(password);
	}
	
	public void clickbutton() {
		driver.findElement(clickbutton).click();
	}
	 public  String dashboard() {
		 return driver.findElement(dashboard).getText();
	 }
	
	public String getError() {
		return driver.findElement(errormessage).getText();
	}
	
	public String blankmsg() {
		return driver.findElement(blankfield).getText();
	}
	// Reusable combined method
	public void signin(String name , String password) {
		username(name);
		password(password);
		clickbutton();		
	}
}
	
	


