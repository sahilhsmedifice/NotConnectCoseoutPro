package AutodeskClassesTest;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import AutodeskClassesPage.AutodeskSetttingPage;
import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.SettingPage;

public class AutodeskSettingtest extends GlobalData{
 
	
	 @Test   (priority = 1)
	    public void Autodesk_createCloseoutType() throws InterruptedException {
			 
		 Initialize();
	     LoginCredentials();
	     selectAutodeskProject();
	        
	     AutodeskSetttingPage add = new AutodeskSetttingPage(driver);
	
		 JavascriptExecutor js1 = (JavascriptExecutor) driver;
	     js1.executeScript("document.body.style.zoom='90%'");
		 Thread.sleep(3000);
		 add.clickSettings();
		 Thread.sleep(3000);
		 add.gotoCloseoutSetting();
		 Thread.sleep(3000);
		 add.addCloseoutType("CloseoutTypeAutomation");
		 
		 
		 
		 
		 
	 }
	
	
	 @Test        (priority = 2)
	    public void Autodesk_upadteCloseoutType() throws InterruptedException {
		 
		 AutodeskSetttingPage update = new AutodeskSetttingPage(driver);
		  
		 Thread.sleep(10000);
		 update.ScrollBottom();
		 Thread.sleep(3000);
		 update.updateCloseoutType("CloseoutTypeAutomationUpdated");
		  
	
	 }
	
	 @Test        (priority = 3)
	    public void Autodesk_deleteCloseoutType() throws InterruptedException {
	 
		 AutodeskSetttingPage delete = new AutodeskSetttingPage(driver);
		  
		 Thread.sleep(10000);
		 delete.ScrollBottom();
		 Thread.sleep(3000);
		 delete.deleteCloseoutType();
		 
		 
		 
	 }
	
	
	
	// phase setting 
	 

	 @Test     (priority = 4)
	    public void Autodesk_createPhase() throws InterruptedException {
	 
		 AutodeskSetttingPage createphase = new AutodeskSetttingPage(driver);
		 
		 Thread.sleep(5000);
		 createphase.clickPhaseSetting();
		 Thread.sleep(3000);
		 createphase.onffToggle();
		 Thread.sleep(3000);
		 
		 createphase.createPhase();
		  
	  
		 
	 }
	
	  
	 
	 @Test     (priority = 5)
	    public void Autodesk_updatePhase() throws InterruptedException {
	 
		 AutodeskSetttingPage editphase = new AutodeskSetttingPage(driver);
		 Thread.sleep(4000);
		 		 
		 editphase.updatePhase();
		  
		 
	 }
	
	 
	 @Test     (priority = 6)
	    public void Autodesk_deletePhase() throws InterruptedException {
	 
		 AutodeskSetttingPage deletephase = new AutodeskSetttingPage(driver);
		 Thread.sleep(4000);		 		 

		 deletephase.deletePhase();
		 
		 
		 Thread.sleep(3000);
		  driver.close();
		  
		  
	 }
	 
	 
	  
	  
	
	
	
	
	
}
