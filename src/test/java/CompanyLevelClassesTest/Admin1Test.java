package CompanyLevelClassesTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import CompantLevelClassesPage.Admin1Page;
import CompantLevelClassesPage.GlobalData;
import CompantLevelClassesPage.MyProfilePage;

public class Admin1Test extends GlobalData{

	
	
	@Test  (priority=1) 
	public void CreateWarrantyCustomField() throws InterruptedException {
		
		Initialize();
		LoginCredentials();
			 
		Thread.sleep(3000);		
		ProfileDropdown();		 
		Admin1Page create = new Admin1Page(driver);	
		 
		Thread.sleep(2000);		
		create.gotoAdmin();
		Thread.sleep(2000);		
		ProfileDropdown();		
		create.gotoWarrantyTicketSetting();	 
		Thread.sleep(2000);		
		create.createWarrantyCustomField("automation - warranty custom field");
		
		
		System.out.println(getTooltipValidation());		 	 
		String actualText1 =  getTooltipValidation();
		Assert.assertEquals(actualText1, "Custom field(s) added successfully.");
     		 
		
	}
	
	
	
	@Test  (priority=2) 
	public void EditWarrantyCustomField() throws InterruptedException {
		
		 
		Thread.sleep(5000);			 
		Admin1Page Edit = new Admin1Page(driver);	
		 
		Edit.editWarrantyCustomField("automation - warranty custom field - Updated");	
		
		System.out.println(getTooltipValidation());		 			 	 
		String actualText2 =  getTooltipValidation();
		Assert.assertEquals(actualText2, "Column updated successfully.");  
     		 
		
	}
	
	
	
	@Test  (priority=3) 
	public void DeleteWarrantyCustomField() throws InterruptedException {
		
		 
		Thread.sleep(5000);			 
		Admin1Page delete = new Admin1Page(driver);	
		 
	   delete.deleteWarrantyCustomField();
	 
	   Thread.sleep(800);
	    System.out.println(getTooltipValidation());		 		 	 
//		String actualText3 =  getTooltipValidation();
//		Assert.assertEquals(actualText3, "Warranty Custom Field deleted successfully.");  
		Thread.sleep(8000);	
		delete.BackToAdmin();
		
	}

	
	
	
	// Notification Rules
	
	@Test  (priority=4) 
	public void CreateCloseoutNotificationSetting() throws InterruptedException {
		
		 
		Thread.sleep(3000);			 
		Admin1Page add = new Admin1Page(driver);	
		  
		add.gotoNotificationSetting();
		add.createCloseoutNotificationRule();
		  
		
	}
	
	
	@Test  (priority=5) 
	public void EditCloseoutNotificationSetting() throws InterruptedException {
				 
		Thread.sleep(5000);			 
		Admin1Page edit = new Admin1Page(driver);			  
		 edit.editCloseoutNotificationRule();		  
		
	}
	
	
	 
	@Test  (priority=6) 
	public void DisableCloseoutNotificationSetting() throws InterruptedException {
				 
		Thread.sleep(5000);			 
		Admin1Page disable = new Admin1Page(driver);			  
	 	
		disable.clickEnableDisable();
		
		System.out.println(getTooltipValidation());		 		 	 
		String actualText4 =  getTooltipValidation();
//		Assert.assertEquals(actualText4, "Notification rule deactivated.");  
		
	}
	 
	
	
	@Test  (priority=7) 
	public void EnableCloseoutNotificationSetting() throws InterruptedException {
				 
		Thread.sleep(5000);			 
		Admin1Page disable = new Admin1Page(driver);			  
	 	
		disable.clickEnableDisable();
		
		System.out.println(getTooltipValidation());		 		 	 
		String actualText5 =  getTooltipValidation();
//		Assert.assertEquals(actualText5, "Notification rule activated.");  
		
	}
	
	
	
	@Test  (priority=8) 
	public void DeleteCloseoutNotificationSetting() throws InterruptedException {
				 
		Thread.sleep(5000);			 
		Admin1Page delete = new Admin1Page(driver);			  
	 	
		delete.deletecloseoutnotification();		
		  
	}
	
	
	@Test  (priority=9) 
	public void CreateWarrantyNotificationSetting() throws InterruptedException {
				 
		Thread.sleep(3000);			 
		Admin1Page add = new Admin1Page(driver);			  		 
		add.createWarrantyNotificationRule();		  
		
	}
	
	
	@Test  (priority=10) 
	public void EditWarrantyNotificationSetting() throws InterruptedException {
				 
		Thread.sleep(5000);			 
		Admin1Page edit = new Admin1Page(driver);			  
		 
		edit.editCloseoutNotificationRule();
		
	}

	
	@Test  (priority=11) 
	public void DisableWarrantyNotificationSetting() throws InterruptedException {
				 
		Thread.sleep(5000);			 
		Admin1Page disable = new Admin1Page(driver);			  
	 	
		disable.clickEnableDisable();
		
		System.out.println(getTooltipValidation());		 		 	 
		String actualText6 =  getTooltipValidation();
//		Assert.assertEquals(actualText6, "Notification rule deactivated.");  
		
	}
	 
	
	 
	
	@Test  (priority=12) 
	public void EnableWarrantyNotificationSetting() throws InterruptedException {
				 
		Thread.sleep(5000);			 
		Admin1Page disable = new Admin1Page(driver);			  
	 	
		disable.clickEnableDisable();
		
		System.out.println(getTooltipValidation());		 		 	 
		String actualText7 =  getTooltipValidation();
//		Assert.assertEquals(actualText7, "Notification rule activated.");  
		
	}
	
	
	
	@Test  (priority=13) 
	public void DeleteWarrantyNotificationSetting() throws InterruptedException {
				 
		Thread.sleep(5000);			 
		Admin1Page delete = new Admin1Page(driver);			  
	 	
		delete.deletecloseoutnotification();		
		 
		
		Thread.sleep(5000);	
		driver.close();
		  
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
