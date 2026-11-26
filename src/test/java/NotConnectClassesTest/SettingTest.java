package NotConnectClassesTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.SettingPage;

public class SettingTest extends GlobalData{

	 	
	
	 @Test   (priority = 1)
	    public void createCloseoutType() throws InterruptedException {
	
		 
		 Initialize();
	     LoginCredentials();
	     selectProject();
	        
		 SettingPage add = new SettingPage(driver);
	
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
	    public void upadteCloseoutType() throws InterruptedException {
		 
		 SettingPage update = new SettingPage(driver);
		 Thread.sleep(10000);
		 update.ScrollBottom();
		 Thread.sleep(3000);
		 update.updateCloseoutType("CloseoutTypeAutomationUpdated");
		  
	
	 }
	
	 @Test        (priority = 3)
	    public void deleteCloseoutType() throws InterruptedException {
	 
		 SettingPage delete = new SettingPage(driver);
		 Thread.sleep(10000);
		 delete.ScrollBottom();
		 Thread.sleep(3000);
		 delete.deleteCloseoutType();
		 
		 
		 
	 }
	
	
	
	// phase setting 
	 

	 @Test     (priority = 4)
	    public void createPhase() throws InterruptedException {
	 
		 SettingPage createphase = new SettingPage(driver);
		 
		 Thread.sleep(5000);
		 createphase.clickPhaseSetting();
		 Thread.sleep(3000);
		 createphase.onffToggle();
		 Thread.sleep(3000);
		 
		 createphase.createPhase();
		  
	  
		 
	 }
	
	  
	 
	 @Test     (priority = 5)
	    public void updatePhase() throws InterruptedException {
	 
		 SettingPage editphase = new SettingPage(driver);
		 Thread.sleep(4000);
		 		 
		 editphase.updatePhase();
		  
		 
	 }
	
	 
	 @Test     (priority = 6)
	    public void deletePhase() throws InterruptedException {
	 
		 SettingPage deletephase = new SettingPage(driver);
		 Thread.sleep(4000);		 		 
 
		 deletephase.deletePhase();
		 
		 
		 Thread.sleep(3000);
		  driver.close();
		  
		  
	 }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	
	
}
