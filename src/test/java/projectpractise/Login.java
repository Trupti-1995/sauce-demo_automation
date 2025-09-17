package projectpractise;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseclass.base;
import baseclass.loginpage;

public class Login extends base {
@Test
public void open() {
	loginpage lg  =new loginpage(driver);
	lg.signin("standard_user", "secret_sauce");
  Assert.assertEquals(lg.dashboard(), "Swag Labs","dashboard not display");	 
  System.out.println("Thread ID: " + Thread.currentThread().getId());

}
	
	@Test
public void invalid() {
	loginpage lg  =new loginpage(driver);
 lg.signin("trupti", "123");
  String errortext =lg.getError();
 Assert.assertTrue(errortext.contains("Username and password do not match any user in this service"));
 System.out.println("Thread ID: " + Thread.currentThread().getId());

 
}

  @Test
public void invaliduser() {
	loginpage lg  =new loginpage(driver);
	lg.signin("", "");
	String blk =lg.getError();
	 Assert.assertTrue(blk.contains("Username is required"));
	 System.out.println("Thread ID: " + Thread.currentThread().getId());



}
	
}
	
	 
	 
	
	
	



	


	

