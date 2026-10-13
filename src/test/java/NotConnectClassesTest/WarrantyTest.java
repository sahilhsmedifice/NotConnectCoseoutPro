package NotConnectClassesTest;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.WarrantyPage;

public class WarrantyTest extends GlobalData {

    @Test(priority = 1)
    public void createWarrantyTicket() throws InterruptedException, AWTException {

        Initialize();
        LoginCredentials();
        selectProject();
        
       
        
        WarrantyPage add = new WarrantyPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        Thread.sleep(3000);
        
        // Open warranty module
        wait.until(ExpectedConditions.elementToBeClickable(add.Warrantticket)).click();
        
        Thread.sleep(2000);
        add.slelectWarrantyDuration();       

        Thread.sleep(5000);
        // Click create
        wait.until(ExpectedConditions.elementToBeClickable(add.craetewarranty)).click();

        Thread.sleep(8000);
        // Fill basic details
         add.addWarrantyDetails1("automation warranty 1", "Test automation warranty Description");
        
        Thread.sleep(3000);
        add.addWarrantyDetails2();             
         
        Thread.sleep(3000);
        // Fill dynamic custom fields
        add.fillMandatoryCustomFields();
                        
         Thread.sleep(3000);
            
        
        add.uploadWarrantyAttachment();
         
         add.clickCreateWarrantyBtn();
         
         
    }
    
     
    
    
    @Test   (priority = 2)
    public void UpdateWarrantyTicket() throws InterruptedException {
    	
    	 WarrantyPage update = new WarrantyPage(driver);
       
         Thread.sleep(3000);         
        
    	update.getWarranty1();
    	Thread.sleep(3000);      
         
        update.clickEdit();
        Thread.sleep(5000);
         
    	update.editTitle("automation warranty 1 - Updated");
    	
    	 Thread.sleep(3000);
    	update.clickUpdateWarranty();
    	Thread.sleep(3000);
         
    	
    }
    
    
    
    
    @Test    (priority = 3)
    public void SuspendAndResumeTicket() throws InterruptedException {
    	
    	 WarrantyPage suspend = new WarrantyPage(driver);
    
    	JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("document.body.style.zoom='90%'");
    	 
    	Thread.sleep(5000);           	
    	suspend.suspendWarranty();    	
    	
    	 Thread.sleep(4000);     
    	suspend.ResumeWarranty();
    
    	JavascriptExecutor js2 = (JavascriptExecutor) driver;
    	js2.executeScript("document.body.style.zoom='100%'");
    	
    }
    
    
    
    
    
    @Test (priority = 4)
     public void closeWarrantyTicket() throws InterruptedException, AWTException {
    	 
    	 WarrantyPage close = new WarrantyPage(driver);
    	        	 
         Thread.sleep(3000);           	 
    	 close.closeWarranty1("automated close warranty comment");
    	    	 
   // robot class use for upload attachment 	 
    	 
    	   Thread.sleep(1000);			
		    driver.findElement(By.xpath("//i[@class='fa fa-cloud-upload']")).click();
	 
		    UploadFileRobot();		    
		    
		    close.clickCloseWarranty();
		  
    	 
     }
    
     
    
    @Test    (priority = 5)
    
    public void DeleteWarranty() throws InterruptedException {
    	
    	 WarrantyPage delete = new WarrantyPage(driver);
            	
         Thread.sleep(3000);
    
    delete.deleteWarranty();
    Thread.sleep(2000);
    
 
    
    }
     
    
    
    
@Test    (priority = 6)
    
    public void  PermanentDeleteWarranty() throws InterruptedException {
    	
    	 WarrantyPage pdelete = new WarrantyPage(driver);
            	
         Thread.sleep(3000);    
    
    pdelete.clickArchive();
    Thread.sleep(2000);
     
    pdelete.permanentDeleteWarranty();
     
    
    Thread.sleep(2000);
    driver.close();
    
    }
     
    
     
    
    
    
    
    
    
    
    
    
    
    
}

 

 