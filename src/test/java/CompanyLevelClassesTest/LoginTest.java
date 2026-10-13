package CompanyLevelClassesTest;


import org.openqa.selenium.By;
import org.testng.annotations.Test;

import CompantLevelClassesPage.GlobalData;
import CompantLevelClassesPage.LoginPage;
import junit.framework.Assert;



public class LoginTest extends GlobalData {

	
	@Test (priority = 1)
	public void LoginWithWrongEmail() throws InterruptedException{	 
		
		Initialize();	
		LoginPage login = new LoginPage(driver);		
		 login.Login("sahil@hsmedifice.com", "Test@1234");	
		 Thread.sleep(1000);
		 
		 System.out.println(login.getValidationMessage());
		 
	     Assert.assertEquals(login.getValidationMessage().trim(),"User Not found.");		 
	   
		 
	}
	
 
 
	@Test (priority = 2)
	public void LoginWithWrongPassword() throws InterruptedException{
		
		LoginPage login = new LoginPage(driver);
	    Thread.sleep(5000);
		login.Login("sahil.chauhan@hsmedifice.com", "Test@123456");
		Thread.sleep(1000);
		
        System.out.println(login.getValidationMessage());
		 
	     Assert.assertEquals(login.getValidationMessage().trim(),"Invalid password.You have 4 attempts remaining");
		
		
	}
	
	
	
	@Test (priority = 3)
	public void LoginWithWrongEmailandPassword() throws InterruptedException{	 
	 
		LoginPage login = new LoginPage(driver);		
		 Thread.sleep(5000);
		 login.Login("sahil@hsmedifice.com", "Test@1234567");	
		 Thread.sleep(1000);
		 
		 System.out.println(login.getValidationMessage());		 
	     Assert.assertEquals(login.getValidationMessage().trim(),"User Not found.");		 
	   
		 
	}
	
	
	  
	
	
	@Test  (priority = 4)
	public void LoginWithValidCredentials() throws InterruptedException {	
		
		LoginPage login = new LoginPage(driver);
		Thread.sleep(5000);
		login.Login("sahil.chauhan@hsmedifice.com", "Test@1234");
								
		System.out.println(login.validateLogin());		 
	    Assert.assertEquals(login.validateLogin().trim(),"Projects");	     
		
		Thread.sleep(3000);
	     	     	         
	}
	 
	
	
	@Test  (priority = 5)
	public void VerifyLogout() throws InterruptedException {	
	
		Logout();				
		Thread.sleep(2000);
	     	     	         
	}
	 
	 
	
	@Test  (priority = 6)
	public void ForgotPasswordWithUnregisteredEmail() throws InterruptedException {	
		
		LoginPage forget = new LoginPage(driver);
		   
		Thread.sleep(3000);
		driver.findElement(By.cssSelector(".lp-forgot")).click();
		
		forget.ForgetPassword("sahil.abcm@hsmedifice.com");
			 					
		System.out.println(forget.ForgetPasswordValidations1());		 
//	    Assert.assertEquals(forget.ForgetPasswordValidations1().trim(),"We couldn’t find an account with this email.");	     
		
		Assert.assertEquals(
		        forget.ForgetPasswordValidations1().replace("×", "").trim(),
		        "We couldn’t find an account with this email."
		    );     
	     	     	     
	     
	}
	
	
	@Test  (priority = 7)
	public void ForgotPasswordWithRegisteredEmail() throws InterruptedException {	
		
		LoginPage forget = new LoginPage(driver);
		Thread.sleep(4000);
		
		forget.ForgetPassword("sahil.chauhan@hsmedifice.com");		
		 					
		System.out.println(forget.ForgetPasswordValidations2());		 
//	    Assert.assertEquals(forget.ForgetPasswordValidations2().trim(),"A verification link has been sent to your email.");	     
		
		 Assert.assertEquals(
			        forget.ForgetPasswordValidations2().replace("×", "").trim(),
			        "A verification link has been sent to your email."
			    );   
		
		
	    Thread.sleep(3000);
		  driver.close();
	     	     	     
	     
	}
	
	
	  
	
	 
	
	
	
}