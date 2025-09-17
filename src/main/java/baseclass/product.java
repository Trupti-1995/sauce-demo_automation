package baseclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class product {
	
	protected WebDriver driver;
	
	// Constructor
	public  product(WebDriver driver) {
		this.driver = driver;			
	}	
		
	By addproduct = By.id("add-to-cart-sauce-labs-bike-light");
	By addcart =By.className("shopping_cart_badge");
	
		
	public void addproduct() {
	driver.findElement(addproduct).click();	
	}
	
  public void addcart() {
	  driver.findElement(addcart).click();
  }
		
  
  
}
