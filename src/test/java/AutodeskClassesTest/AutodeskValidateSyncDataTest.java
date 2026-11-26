package AutodeskClassesTest;

 
import org.openqa.selenium.By;
 import org.openqa.selenium.WebElement;
 import org.testng.annotations.Test;

import AutodeskClassesPage.AutodeskSyncDataValidatePage;
import CompantLevelClassesPage.GlobalData;
 
public class AutodeskValidateSyncDataTest extends GlobalData {

	 
	
	@Test(priority = 1)
	public void AutodeskDrawingsValidate() throws Exception {

	    Initialize();
	    LoginCredentials();
	    selectAutodeskProject();

	    AutodeskSyncDataValidatePage drawings = new AutodeskSyncDataValidatePage(driver);

	    drawings.gotodrawings();
	    Thread.sleep(5000);
	    
	    driver.findElement(By.xpath("//a[@role='tab']")).click();
	    Thread.sleep(5000);

	    driver.findElement(By.xpath("//td")).click();
	    Thread.sleep(8000);

	    WebElement canvas = driver.findElement(By.cssSelector("canvas.upper-canvas"));

	    if (!canvas.isDisplayed()) {
	        throw new Exception("Drawing did not open successfully.");
	    }

	    System.out.println("Drawing opened successfully.");
		 
	
	Thread.sleep(5000);
 //   driver.findElement(By.cssSelector(".p-dialog-header-close-icon.ng-tns-c266-23.pi.pi-times")).click();	
  	driver.navigate().refresh();
  	
	}
	
	
	@Test(priority = 2)
	public void AutodeskSpecificationsValidate() throws Exception {

	    AutodeskSyncDataValidatePage specifications =
	            new AutodeskSyncDataValidatePage(driver);

	    specifications.gotospecification();
	    Thread.sleep(10000);

//	    driver.findElement(By.xpath("//a[@role='tab']")).click();
//	    Thread.sleep(5000);
//
//	    driver.findElement(By.xpath("//span[@title='View Attachment']")).click();
//	    Thread.sleep(8000);
//
//	    WebElement pdf = driver.findElement(By.id("iframe-doc-viewer"));
//
//	    if (!pdf.isDisplayed()) {
//	        throw new Exception("Specification did not open successfully.");
//	    }
//
//	    System.out.println("Specification opened successfully.");

	    Thread.sleep(5000);

	  //  driver.findElement(By.cssSelector(".fa.fa-times-circle")).click();
	    driver.navigate().refresh();
	    
	}
	 
	 

	
	
	

	@Test(priority = 3)
	public void AutodeskRFIValidate() throws Exception {

	    AutodeskSyncDataValidatePage Rfi =
	            new AutodeskSyncDataValidatePage(driver);

	    Rfi.gotoRfi();
	    Thread.sleep(10000);

//	    driver.findElement(By.xpath("//a[@role='tab']")).click();
//	    Thread.sleep(5000);
//
//	    driver.findElement(By.cssSelector(".fa.fa-paperclip.attachment-icon.light-grey")).click();
//	    Thread.sleep(8000);
//
//	    WebElement pdf = driver.findElement(By.id("iframe-doc-viewer"));
//
//	    if (!pdf.isDisplayed()) {
//	        throw new Exception("RFI did not open successfully.");
//	    }
//
//	    System.out.println("RFI opened successfully.");
//
//	    Thread.sleep(5000);

	  //  driver.findElement(By.cssSelector(".fa.fa-times-circle")).click();
	    driver.navigate().refresh();
	    
	    
	}
	 
	 

	
	@Test(priority = 4)
	public void AutodeskSubmittalsValidate() throws Exception {

	    AutodeskSyncDataValidatePage submittals =
	            new AutodeskSyncDataValidatePage(driver);

	    submittals.gotoSubmittals();
	    Thread.sleep(10000);

	    driver.findElement(By.xpath("//a[@role='tab']")).click();
	    Thread.sleep(5000);

	    driver.findElement(By.xpath("(//span[@title='View Attachment'])[1]")).click();
	    Thread.sleep(8000);

	    WebElement pdf = driver.findElement(By.id("iframe-doc-viewer"));

	    if (!pdf.isDisplayed()) {
	        throw new Exception("Submittals did not open successfully.");
	    }

	    System.out.println("Submittals opened successfully.");

	    Thread.sleep(5000);

	    driver.findElement(By.cssSelector(".fa.fa-times-circle")).click();
	    
	    
	    
	    
	    
		Thread.sleep(10000);	
		driver.close();
	    
	}
	 
	
	
	 
	
	
	
	
	
	
	
	
	
	
	
	
	 
	
	
}
