package AutodeskClassesTest;

import java.awt.AWTException;
import java.time.Duration;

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

public class AutodeskWarrantyTest extends GlobalData{
	
	


	  @Test    (priority = 1)
	    public void Autodesk_AddWorkFlowTemplate() throws InterruptedException {
	    		    	 
	         Initialize();
	         LoginCredentials();
	         selectAutodeskProject();	         
	          
	         AutodeskWarrantyPage addworkflow = new AutodeskWarrantyPage(driver);
	         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	         Thread.sleep(3000);	         
	         // Open warranty module
	         wait.until(ExpectedConditions.elementToBeClickable(addworkflow.Warrantticket)).click();
	         
	         Thread.sleep(2000);
	//       add.slelectWarrantyDuration();       
	         
	         Thread.sleep(2000);	         
	         
	         addworkflow.gotoWorkflowTemplate();
	         addworkflow.addWaaarntyTemplate("Test Automation Template", "12");
	         	          
	           
	        // Workflow Template Added Successfully.
	    	
	    }

    
     
	 
	  @Test    (priority = 2)
	    public void Autodesk_EditWorkflowtemplate() throws InterruptedException {
	    	
		  AutodeskWarrantyPage editworkflow = new AutodeskWarrantyPage(driver);
	    	    	  
	    	 editworkflow.editTemplate("Test Automation Template - Updated ", "14");
	    	 
	    	
	    }
	 
	   

	  @Test    (priority = 3)
	    public void Autodesk_DeleteWorkflowTemplate() throws InterruptedException {
	    	
		  AutodeskWarrantyPage deleteworkflow = new AutodeskWarrantyPage(driver);
	    
	    	 Thread.sleep(4000);
	    	 deleteworkflow.deletetemplate();
	    	 
	    	 //Deleted 1 Workflow Template(s).
	    	 
	    	 Thread.sleep(4000);
	    	 
	    	 driver.findElement(By.xpath("//button[.=' Back ']")).click();
	    	
	    }
	
	  
	
	

  @Test(priority = 4)
  public void Autodesk_CreateWarrantyTicket() throws InterruptedException, AWTException {

   
	  AutodeskWarrantyPage add = new AutodeskWarrantyPage(driver);
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
 
//      add.slelectWarrantyDuration();       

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
  public void Autodesk_UpdateWarrantyTicket() throws InterruptedException {
  	
	  AutodeskWarrantyPage update = new AutodeskWarrantyPage(driver);
     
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
  public void Autodesk_SuspendWarrantyTicket() throws InterruptedException {
  	
	  AutodeskWarrantyPage suspend = new AutodeskWarrantyPage(driver);
  
  	 ((JavascriptExecutor) driver).executeScript("document.body.style.zoom='80%'");
  	 
  	Thread.sleep(5000);           	
  	suspend.suspendWarranty();    	
  	
  	  
  	 
  	
  }
  
  
  
  
  @Test    (priority = 7)
  public void Autodesk_ResumeWarrantyTicket() throws InterruptedException {
  	
	  AutodeskWarrantyPage resume = new AutodeskWarrantyPage(driver);
      	   	    	
  	 Thread.sleep(5000);     
  	 resume.ResumeWarranty();
  
  	JavascriptExecutor js2 = (JavascriptExecutor) driver;
  	js2.executeScript("document.body.style.zoom='100%'");
  	
  }
  
  
  
  
  
  
  @Test (priority = 8)
   public void Autodesk_CloseWarrantyTicket() throws Exception {
  	 
	  AutodeskWarrantyPage close = new AutodeskWarrantyPage(driver);
  	        	 
       Thread.sleep(3000);           	 
  	 close.closeWarranty1("automated close warranty comment");
  	    	 
 // robot class use for upload attachment 	 
  	 
  	   Thread.sleep(1000);			
		    driver.findElement(By.xpath("//i[@class='fa fa-cloud-upload']")).click();
	 
		    UploadFileRobot();	
		//    uploadFile();
		    
		    close.clickCloseWarranty();
		    
		    Thread.sleep(5000);
		  driver.navigate().refresh();
  	 
   }
  
   
  
  @Test    (priority = 9)
  
  public void Autodesk_DeleteWarranty() throws InterruptedException {
  	
	  AutodeskWarrantyPage delete = new AutodeskWarrantyPage(driver);
          	
       Thread.sleep(10000);
  
  delete.deleteWarranty();
  Thread.sleep(2000);
  

  
  }
   
  
  
  
@Test    (priority = 10)
  
  public void Autodesk_PermanentDeleteWarranty() throws InterruptedException {
  	
	AutodeskWarrantyPage pdelete = new AutodeskWarrantyPage(driver);
          	
       Thread.sleep(3000);    
  
  pdelete.clickArchive();
  Thread.sleep(2000);
   
  pdelete.permanentDeleteWarranty();   
  pdelete.gotoAllTab();
  
 
  
  }
   
  
   
  /////////////////////////////////////////////
  
  

@Test(priority = 11)	
public void Autodesk_ImportWarrantyTickets() throws InterruptedException {

	AutodeskWarrantyPage Import = new AutodeskWarrantyPage(driver);
	
	Thread.sleep(3000);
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
public void Autodesk_BulkCloseWarranty() throws InterruptedException {


	AutodeskWarrantyPage BulKEdit = new AutodeskWarrantyPage(driver);

	 Thread.sleep(10000);	
	
	WebElement selectAll = driver.findElement(
		    By.xpath("//tr/th[1]//input[@type='checkbox']")
		);

		((JavascriptExecutor) driver).executeScript(
		    "arguments[0].click();", selectAll
		);
		 
	
  Thread.sleep(2000);		    

   
  BulKEdit.bulkClosewarranty("bulk warranties closed");
  
	Thread.sleep(500);	
//	System.out.println(getTooltipValidation());   
//
//	String actualText2 =  getTooltipValidation();
//	Assert.assertEquals(actualText2, "Multiple Warranty Tickets Updated Successfully.");

}





@Test(priority = 13)	
public void Autodesk_BulkDeleteWarranties() throws InterruptedException {


	AutodeskWarrantyPage BulkDelete = new AutodeskWarrantyPage(driver);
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
public void Autodesk_BulkPermanentDeleteWarranties() throws InterruptedException {


	AutodeskWarrantyPage BulkPDelete = new AutodeskWarrantyPage(driver);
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
