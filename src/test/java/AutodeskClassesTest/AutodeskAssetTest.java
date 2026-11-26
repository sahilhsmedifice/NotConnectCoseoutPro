package AutodeskClassesTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import AutodeskClassesPage.AutodeskAssetPage;
import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.AssetsPage;

public class AutodeskAssetTest extends GlobalData {

	

	@Test    (priority = 1)
    public void createAsset() throws InterruptedException {
        Initialize();
        LoginCredentials();
        selectAutodeskProject();
    	       
        AutodeskAssetPage add = new AutodeskAssetPage(driver);
		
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
    
		
	 
	@Test(priority = 2)
	public void editAsset() throws InterruptedException {

	    AutodeskAssetPage edit = new AutodeskAssetPage(driver);

	    Thread.sleep(5000);
	    edit.clickEdit();
	    Thread.sleep(3000);    
	    edit.editasset("AutomationAsset1 Updated");	       
	    
	     
	    
	}
	  
	
	
	@Test (priority = 3)
	public void deleteAsset() throws InterruptedException {
		
		AutodeskAssetPage delete = new AutodeskAssetPage(driver);
		delete.DeleteAsset();
	
	
	}
	
	
	 
	
	
	
	
	
}
