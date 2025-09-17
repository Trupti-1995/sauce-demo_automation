package projectpractise;

import org.testng.annotations.Test;

import baseclass.base;
import baseclass.loginpage;
import baseclass.outprocess;
import baseclass.product;

public class checkoutprocess extends base {
	
		
		@Test
		public void checkout() {
		loginpage lg = new loginpage(driver);
		lg.signin("standard_user", "secret_sauce");
		
		product pd = new product(driver);
		pd.addproduct();
		pd.addcart();
			
		outprocess ojb = new outprocess(driver);
		ojb.chkout();
		ojb.checkoutdetails("trupti", "desai", "abc");
		ojb.Continue();
		System.out.println("Thread ID: " + Thread.currentThread().getId());

		
		
		
		
		}
		
		
	}



