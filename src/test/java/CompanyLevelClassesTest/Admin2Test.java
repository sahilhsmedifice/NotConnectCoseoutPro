package CompanyLevelClassesTest;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import CompantLevelClassesPage.Admin1Page;
import CompantLevelClassesPage.Admin2Page;
import CompantLevelClassesPage.GlobalData;

public class Admin2Test extends GlobalData{

	
	
	@Test  (priority=1) 
	public void CreateAssetCustomField() throws InterruptedException {
		
		Initialize();
		LoginCredentials();
			 
		Thread.sleep(5000);		
		ProfileDropdown();	
		
		Admin2Page create = new Admin2Page(driver);
		
		Thread.sleep(2000);
		create.gotoAdmin();
		ProfileDropdown();
     	
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("document.body.style.zoom='90%'");
		
        Thread.sleep(2000);
		create.gotoAssetTicketSetting();	
		
		Thread.sleep(2000);		
		
		create.CreateAssetCustomField("Automation - Custom Warranty Field");
		 
		Thread.sleep(300);	
		
		System.out.println(getTooltipValidation());		 			 	 
		String actualText1 =  getTooltipValidation();
		Assert.assertEquals(actualText1, "Asset added successfully.");  
		
		
	}
	
	

	@Test  (priority=2) 
	public void EditAssetCustomField() throws InterruptedException {
		
		 
		Thread.sleep(5000);			 
		Admin2Page Edit = new Admin2Page(driver);	
		 
		 Edit.EditAssetCustomField("Automation - Custom Warranty Field Updated");
		
		System.out.println(getTooltipValidation());		 			 	 
		String actualText2 =  getTooltipValidation();
		Assert.assertEquals(actualText2, "Custom Asset updated successfully.");  
     		 
		
	}
	
	
	
	

	@Test  (priority=3) 
	public void DeleteAssetCustomField() throws InterruptedException {
		
		 
		Thread.sleep(5000);			 
		Admin2Page delete = new Admin2Page(driver);	
	 
		delete.deleteAssetCustomField();
		Thread.sleep(500);		
		System.out.println(getTooltipValidation());		 			 	 
		String actualText3 =  getTooltipValidation();
		Assert.assertEquals(actualText3, "Custom Asset deleted successfully.");  
     		 
		
		Thread.sleep(3000);	
		delete.BackToAdmin();
		
	}
	
	
	// checklist Template
	
	@Test  (priority=4) 
	public void CreateChecklistTemplate() throws InterruptedException {
		
		 
		Thread.sleep(5000);			 
		Admin2Page add = new Admin2Page(driver);	
	 	 
		add.gotochecklisttemplate();
		add.createChecklisttemplate("Automation Checklist Template","Automation Task Template");
		 				
		System.out.println(getTooltipValidation());		 			 	 
		String actualText4 =  getTooltipValidation();
		Assert.assertEquals(actualText4, "Checklist Template created with tasks");  
     		 
		 
	}
	
	
	
	@Test  (priority=5) 
	public void EditChecklistTemplate() throws InterruptedException {
		
		 
		Thread.sleep(5000);			 
		Admin2Page edit = new Admin2Page(driver);	
	 	 
		 
		edit.editChecklisttemplate("Automation Checklist Template Updated", "Automation Task Template Updated");
		
		
		 				
		System.out.println(getTooltipValidation());		 			 	 
		String actualText5 =  getTooltipValidation();
		Assert.assertEquals(actualText5, "Checklist Template updated successfully");  
     		 
		 
	}
	
	
	
	@Test  (priority=6) 
	public void DeleteChecklistTemplate() throws InterruptedException {
		
		 
		Thread.sleep(5000);			 
		Admin2Page delete = new Admin2Page(driver);	
	 	 
		  
		delete.deleteChecklistTemplate();
		Thread.sleep(500);		
		System.out.println(getTooltipValidation());		 			 	 
		String actualText6 =  getTooltipValidation();
		Assert.assertEquals(actualText6, "Checklist deleted successfully");  
     		 
		 
		
		
		Thread.sleep(5000);	
		driver.close();
		
		
	}
	
	
	
	 
	
	
	
	
	
	
	
	
	
	
}


 



 