package CompantLevelClassesPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	
	 WebDriver driver;
		
		// constructer
	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }
		
		
		//Locater
	    
	     By email = By.id("lp-email");
	     By password = By.id("lp-password");
	   	 By LoginBtn = By.xpath("//button[.='Sign In']");
	   	 
	   	 
	   	 
	   	 
	   	 // Methods 
	   	 
	   	 public void  Login(String mail, String Password ) {
	   		 
	   	  	 driver.findElement(email).clear();
	   		 driver.findElement(email).sendKeys(mail);	 
	   		 driver.findElement(password).clear();
	   		 driver.findElement(password).sendKeys(Password);	 
	   		 driver.findElement(LoginBtn).click();
	   		 
	   		 
	   	 }
	   	 
	
	   By errorMessage = By.cssSelector(".lp-submit-btn.btn-error");
	   
	   	public String getValidationMessage() {
	        return driver.findElement(errorMessage).getText();
	    }
	   	
	   	

	 By validateProject = By.xpath("//span[.='Projects']");
	 
		public String validateLogin() {
		      return driver.findElement(validateProject).getText();
		  }
	   	 
	   	 
	   	 
	   	 
	   // forget
		
//	 By forget = By.cssSelector(".lp-forgot");
	 By forgetemail = By.xpath("//input[@placeholder='Email *']");
  	 By Submit = By.xpath("//button[.=' Submit ']");
  	 
  	 
  	 public void ForgetPassword(String email) throws InterruptedException {
  //	 driver.findElement(forget).click();
  		 Thread.sleep(2000);
  		 driver.findElement(forgetemail).clear();
  		 driver.findElement(forgetemail).sendKeys(email);
  		 Thread.sleep(3000);
  		 driver.findElement(Submit).click();
  	 }
  	 
  	 
  	 
    By forgetpasswordvalidationInvalid = By.cssSelector(".alert.alert-dismissible.alert-danger.ng-star-inserted");
  	 By forgetpasswordvalidationValid = By.cssSelector(".alert.alert-dismissible.alert-success.ng-star-inserted");
	 
		public String ForgetPasswordValidations1() {
		      return driver.findElement(forgetpasswordvalidationInvalid).getText();
		  }
  	 
		
		public String ForgetPasswordValidations2() {
		      return driver.findElement(forgetpasswordvalidationValid).getText();
		  }
		
		
		
		
  	 
	//    .alert.alert-dismissible.alert-success.ng-star-inserted
	
	
	
	
}
