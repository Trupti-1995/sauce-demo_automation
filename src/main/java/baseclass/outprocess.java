package baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class outprocess {
			
			protected WebDriver driver;
			
			// Constructor
			public outprocess(WebDriver driver) {
				this.driver = driver;	
				
			}	
				By checkout =By.id("checkout");
				By firstname =By.id("first-name");
				By lastname=By.id("last-name");
				By zipcode=By.id("postal-code");
				By cnt =By.id("continue");
				
		  public void chkout() {
			  driver.findElement(checkout).click();
			  
		  }

		  public void firstname(String name) {
			  driver.findElement(firstname).sendKeys(name);
		  }

		  public void lastname(String lstname) {
			  driver.findElement(lastname).sendKeys(lstname);
		  }
		  
		  public void postcal(String code) {
			  driver.findElement(zipcode).sendKeys(code);
		  }
		  
		  public void Continue() {
			  driver.findElement(cnt).click();
			  
		  }
		  
		  public void checkoutdetails(String name , String lastname ,String zip) {
			  firstname(name);
			  lastname(lastname);
			  postcal(zip);
			  
			 
		  }
		  
		  
		}



