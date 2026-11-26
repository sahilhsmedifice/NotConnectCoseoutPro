package CompanyLevelClassesTest;
 
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import CompantLevelClassesPage.GlobalData;
import CompantLevelClassesPage.MyProfilePage;

public class MyProfileTest extends GlobalData{
	
	@Test  (priority=1) 
	public void EditMyProfile() throws InterruptedException {
		
		Initialize();
		LoginCredentials();
			 
		Thread.sleep(3000);		
		ProfileDropdown();		 
		MyProfilePage profile = new MyProfilePage(driver);	
		profile.ClickMyprofile();
		Thread.sleep(4000);
		ProfileDropdown();
		Thread.sleep(4000);
		profile.ClickEditIcon();
		Thread.sleep(3000);
		profile.EnterData("Sahil Chauhan", "1234567890", "QA");
		profile.SubmitButton();
		 	 
		System.out.println(profile.NotificationValidations());		 
	    Assert.assertEquals(profile.NotificationValidations().trim(),"Profile Updated Successfully");
		 
		
		
	}
	
	  
	
	
	@Test  (priority=2) 
	public void DisableNotifications() throws InterruptedException {		
		 		 	 
		MyProfilePage Disable = new MyProfilePage(driver);	
		 
		Thread.sleep(8000);	
		Disable.ClickTogglekey();
		 
		System.out.println(Disable.NotificationValidations());		 
	    Assert.assertEquals(Disable.NotificationValidations().trim(),"Notification settings updated successfully.");	   
		
		
	}
	
	
	@Test  (priority=3) 
	public void EnableNotifications() throws InterruptedException {		
		 		 	 
		MyProfilePage Enable = new MyProfilePage(driver);	
		 
		Thread.sleep(8000);	
		Enable.ClickTogglekey();
			
		System.out.println(Enable.NotificationValidations());		 
	    Assert.assertEquals(Enable.NotificationValidations().trim(),"Notification settings updated successfully.");	   
		
		 
		
	}
	
	
	
	
	@Test  (priority=4) 
	public void UploadProfilePIcture() throws InterruptedException {		
		 		 	 
		MyProfilePage picture = new MyProfilePage(driver);	
		 
		Thread.sleep(8000);	
		  
		
		 driver.findElement(By.cssSelector(".profile-img-container input[type='file']")).sendKeys("C:\\Testing Data\\UserDpPng.png");
		
			
		System.out.println(picture.NotificationValidations());		 
	    Assert.assertEquals(picture.NotificationValidations().trim(),"Your profile image updated successfully");	   
		
		 
		
	}
	
	
	 
	
	
	
	@Test   (priority=5) 
	public void ChangePassword() throws InterruptedException {
		
		MyProfilePage password = new MyProfilePage(driver);
		
		Thread.sleep(8000);
		password.changePasswordBtn();
		password.enterCurrentPassword("Test@1234565");
		password.enterNewPassword("Test@1234");
		password.enterConfirmPassword("Test@1234");		
		
		password.changePassword();
		Thread.sleep(500);
		System.out.println( driver.findElement(By.id("swal2-title")).getText()  );
				 
	
		String passwordvalidate = password.getPasswordValidation();
		Assert.assertEquals(passwordvalidate, "Current Password does not match!");
		
	 
		Thread.sleep(5000);	
		driver.close();
		
	
	}
	
	
	
 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}