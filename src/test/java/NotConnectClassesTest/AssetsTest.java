package NotConnectClassesTest;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.AssetsPage;

public class AssetsTest extends GlobalData {

	@Test    (priority = 1)
    public void createAsset() throws InterruptedException {
        Initialize();
        LoginCredentials();
        selectProject();
    	       
       AssetsPage add = new AssetsPage(driver);
		
		Thread.sleep(3000);
		add.clickAsset();
		Thread.sleep(4000);		
		add.clickCreate();		
		
		add.createAsset1("AutomationAsset1");
						
		 // Handle dynamic custom fields
	    add.fillCustomFields();
		
	    Thread.sleep(1000);
		add.clickCreateAsset();
    	
    	
    	
    	
    }  
    
		
	 
	
	
	@Test (priority = 3)
	public void editAsset() throws InterruptedException {
		
		AssetsPage edit = new AssetsPage(driver);
		
		
		  Thread.sleep(5000);
		edit.clickEdit();
		  Thread.sleep(3000);
		edit.editasset("AutomationAsset1 Updated");
		
		 Thread.sleep(3000);
		System.out.println(edit.getAssetName());
		String actualText = edit.getAssetName();		   
	    Assert.assertEquals(actualText, "AUTOMATIONASSET1 UPDATED"); 
		 
	    Thread.sleep(1000);
	    driver.close();
		
	}
	
	
	
	
	
//	@Test (priority = 4)
//	public void deleteAsset() throws InterruptedException {
//		
//		AssetsPage delete = new AssetsPage(driver);
//	
//	
//	
//	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
