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
import org.testng.Assert;
import org.testng.annotations.Test;

import AutodeskClassesPage.AutodeskCloseoutItemPage;
import AutodeskClassesPage.AutodeskWarrantyPage;
import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.WarrantyPage;

public class WarrantyTest extends GlobalData {
	
	
	
	

	  @Test    (priority = 1)
	    public void AAddWorkFlowTemplate() throws InterruptedException {
	    		    	 
	         Initialize();
	         LoginCredentials();
	         Thread.sleep(5000);
	         selectProject();	         
	          
	         WarrantyPage addworkflow = new WarrantyPage(driver);
	         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	         Thread.sleep(3000);	         
	         // Open warranty module
	         wait.until(ExpectedConditions.elementToBeClickable(addworkflow.Warrantticket)).click();
	         
	         Thread.sleep(2000);
	         addworkflow.slelectWarrantyDuration();       
	         
	         Thread.sleep(2000);	         
	         
	         addworkflow.gotoWorkflowTemplate();
	         addworkflow.addWaaarntyTemplate("Test Automation Template", "12");
	         	          
	           
	        // Workflow Template Added Successfully.
	    	
	    }

      
       
	 
	  @Test    (priority = 2)
	    public void EditWorkflowtemplate() throws InterruptedException {
	    	
	    	 WarrantyPage editworkflow = new WarrantyPage(driver);
	    	    	  
	    	 editworkflow.editTemplate("Test Automation Template - Updated ", "14");
	    	 
	    	
	    }
	 
	   
 
	  @Test    (priority = 3)
	    public void DeleteWorkflowTemplate() throws InterruptedException {
	    	
	    	 WarrantyPage deleteworkflow = new WarrantyPage(driver);
	    
	    	 Thread.sleep(4000);
	    	 deleteworkflow.deletetemplate();
	    	 
	    	 //Deleted 1 Workflow Template(s).
	    	 Thread.sleep(4000);
	    	 
	    	 driver.findElement(By.xpath("//button[.=' Back ']")).click();
	    	
	    }
	
	  
	
	

    @Test(priority = 4)
    public void createWarrantyTicket() throws InterruptedException, AWTException {

     
        WarrantyPage add = new WarrantyPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//        Thread.sleep(3000);
//        
//        // Open warranty module
//        wait.until(ExpectedConditions.elementToBeClickable(add.Warrantticket)).click();
//        
//        Thread.sleep(2000);
//        add.slelectWarrantyDuration();       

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
    
     
    
    
    @Test   (priority = 5)
    public void UpdateWarrantyTicket() throws InterruptedException {
    	
    	 WarrantyPage update = new WarrantyPage(driver);
       
         Thread.sleep(3000);         
        
    	update.getWarranty1();
    	Thread.sleep(5000);      
         
        update.clickEdit();
        Thread.sleep(10000);
         
    	update.editTitle("automation warranty 1 - Updated");
    	
    	 Thread.sleep(3000);
    	update.clickUpdateWarranty();
    	Thread.sleep(5000);
         
    	
    }
    
    
    
    
    @Test    (priority = 6)
    public void SuspendWarrantyTicket() throws InterruptedException {
    	
    	 WarrantyPage suspend = new WarrantyPage(driver);
    
    	 ((JavascriptExecutor) driver).executeScript("document.body.style.zoom='80%'");
    	 
    	Thread.sleep(5000);           	
    	suspend.suspendWarranty();    	
    	
    	  
    	 
    	
    }
    
    
    
    
    @Test    (priority = 7)
    public void ResumeWarrantyTicket() throws InterruptedException {
    	
    	 WarrantyPage resume = new WarrantyPage(driver);
        	   	    	
    	 Thread.sleep(5000);     
    	 resume.ResumeWarranty();
    
    	JavascriptExecutor js2 = (JavascriptExecutor) driver;
    	js2.executeScript("document.body.style.zoom='100%'");
    	
    }
    
    
    
    
    
    
    @Test (priority = 8)
     public void closeWarrantyTicket() throws Exception {
    	 
    	 WarrantyPage close = new WarrantyPage(driver);
    	        	 
         Thread.sleep(3000);           	 
    	 close.closeWarranty1("automated close warranty comment");
    	    	 
   // robot class use for upload attachment 	 
    	 
    	   Thread.sleep(1000);			
		    driver.findElement(By.xpath("//i[@class='fa fa-cloud-upload']")).click();
	 
		    UploadFileRobot();	
//		    uploadFile();
		    
		    close.clickCloseWarranty();
		    Thread.sleep(5000);
		    
		    driver.navigate().refresh();
    	 
     }
    
     
    
    @Test(priority = 9)
    
    public void DeleteWarranty() throws InterruptedException {
    	
    	 WarrantyPage delete = new WarrantyPage(driver);
            	
         Thread.sleep(10000);
    
    delete.deleteWarranty();
    Thread.sleep(2000);
    
 
    
    }
     
    
    
    
@Test(priority = 10)
    
    public void PermanentDeleteWarranty() throws InterruptedException {
    	
    	 WarrantyPage pdelete = new WarrantyPage(driver);
            	
         Thread.sleep(3000);    
    
    pdelete.clickArchive();
    Thread.sleep(2000);
     
    pdelete.permanentDeleteWarranty();   
    pdelete.gotoAllTab();
    
   
    
    }
     
    
     
    ////////////////////////////////////////////////////////////
    
    

@Test(priority = 11)	
public void ImportWarrantyTickets() throws InterruptedException {
 
	WarrantyPage Import = new WarrantyPage(driver);
	
	Import.gotoAllTab();
	Thread.sleep(3000);
	Import.clickImport();		
	Import.importCloseoutExcel();				
	Import.clickImportBtn();
			 			
	System.out.println(getTooltipValidation());
	
	String actualText1 =  getTooltipValidation();
	Assert.assertEquals(actualText1, "Warranty Imported Successfully.");
	driver.navigate().refresh();

}



@Test(priority = 12)	
public void BulkCloseWarranty() throws InterruptedException {


	WarrantyPage BulKEdit = new WarrantyPage(driver);
 
	 Thread.sleep(10000);	
	
	WebElement selectAll = driver.findElement(
		    By.xpath("//tr/th[1]//input[@type='checkbox']")
		);

		((JavascriptExecutor) driver).executeScript(
		    "arguments[0].click();", selectAll
		);
		 
	
    Thread.sleep(3000);		    
 
     
    BulKEdit.bulkClosewarranty("bulk warranties closed");
    
	Thread.sleep(500);	
//	System.out.println(getTooltipValidation());   

//	String actualText2 =  getTooltipValidation();
//	Assert.assertEquals(actualText2, "Multiple Warranty Tickets Updated Successfully.");

}





@Test(priority = 13)	
public void BulkDeleteWarranties() throws InterruptedException {


	WarrantyPage BulkDelete = new WarrantyPage(driver);
	Thread.sleep(10000);	
	
	WebElement selectAll = driver.findElement(
		    By.xpath("//tr/th[1]//input[@type='checkbox']")
		);

		((JavascriptExecutor) driver).executeScript(
		    "arguments[0].click();", selectAll
		);
		 		
    Thread.sleep(2000);		    		 
    
    BulkDelete.bulkdeletewarranties();
    
    
    Thread.sleep(500);	
    System.out.println(getTooltipValidation());
    
	String actualText3 =  getTooltipValidation();
	Assert.assertEquals(actualText3, "Warranty Tickets Deleted.");
     
    
}



@Test(priority = 14)	
public void BulkPermanentDeleteWarranties() throws InterruptedException {


	WarrantyPage BulkPDelete = new WarrantyPage(driver);
	Thread.sleep(8000);	
	
	driver.findElement(By.xpath("//label[.='Archive']")).click();	
	
	Thread.sleep(8000);
	
	WebElement selectAll = driver.findElement(
		    By.xpath("//tr/th[1]//input[@type='checkbox']")
		);

		((JavascriptExecutor) driver).executeScript(
		    "arguments[0].click();", selectAll
		);
		 		
    Thread.sleep(2000);		    
			 	
 	
	
    BulkPDelete.bulkpermanentdeletewarranties();
    
    Thread.sleep(500);	
    System.out.println(getTooltipValidation());
    
	String actualText3 =  getTooltipValidation();
	Assert.assertEquals(actualText3, "Warranty Tickets deleted successfully.");
    
	 
	
	
	Thread.sleep(5000);	
	driver.close();
    
	
}



 

    
    
    
    
    
    
    
}

 

 