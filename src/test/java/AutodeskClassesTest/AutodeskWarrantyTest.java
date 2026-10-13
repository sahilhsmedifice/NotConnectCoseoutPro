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

	
	@Test(priority = 1)	
	public void ImportWarrantyTickets() throws InterruptedException {

		Initialize();
		LoginCredentials();
		selectAutodeskProject();

		AutodeskWarrantyPage Import = new AutodeskWarrantyPage(driver);
	
		Import.gotoWarranty();		
		Import.clickImport();		
		Import.importCloseoutExcel();				
		Import.clickImportBtn();
				 			
		System.out.println(getTooltipValidation());
		
		String actualText1 =  getTooltipValidation();
		Assert.assertEquals(actualText1, "Warranty Imported Successfully.");
		driver.navigate().refresh();
	
	}
	
	

	@Test(priority = 2)	
	public void BulkCloseWarranty() throws InterruptedException {
	
	
		AutodeskCloseoutItemPage BulKEdit = new AutodeskCloseoutItemPage(driver);
	 
		 Thread.sleep(10000);	
		
		WebElement selectAll = driver.findElement(
			    By.xpath("//tr/th[1]//input[@type='checkbox']")
			);

			((JavascriptExecutor) driver).executeScript(
			    "arguments[0].click();", selectAll
			);
			 
		
	    Thread.sleep(2000);		    
				 	
		driver.findElement(By.xpath("//li[contains(@ngbtooltip,'Close')]")).click();	 
		driver.findElement(By.id("closedComment")).sendKeys("Test Close Comment");				
		driver.findElement(By.xpath("//button[.=' CLOSE WARRANTY ']")).click();
	    
		Thread.sleep(500);	
		System.out.println(getTooltipValidation());   

		String actualText2 =  getTooltipValidation();
		Assert.assertEquals(actualText2, "Multiple Warranty Tickets Updated Successfully.");
	
	}
	
	
	
	

	@Test(priority = 3)	
	public void BulkDeleteWarranties() throws InterruptedException {
	
	
		AutodeskCloseoutItemPage BulkDelete = new AutodeskCloseoutItemPage(driver);
		Thread.sleep(10000);	
		
		WebElement selectAll = driver.findElement(
			    By.xpath("//tr/th[1]//input[@type='checkbox']")
			);

			((JavascriptExecutor) driver).executeScript(
			    "arguments[0].click();", selectAll
			);
			 		
	    Thread.sleep(2000);		    
				 	
		driver.findElement(By.xpath("//li[@ngbtooltip='Delete']")).click();	   
		driver.findElement(By.xpath("//button[.='Yes, delete it!']")).click();
		
	    Thread.sleep(500);	
	    System.out.println(getTooltipValidation());
	    
		String actualText3 =  getTooltipValidation();
		Assert.assertEquals(actualText3, "Warranty Tickets Deleted.");
	     
	    
	}

	
	
	@Test(priority = 4)	
	public void BulkPermanentDeleteWarranties() throws InterruptedException {
	
	
		AutodeskCloseoutItemPage BulkPDelete = new AutodeskCloseoutItemPage(driver);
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
				 	
		driver.findElement(By.xpath("//li[@ngbtooltip='Delete']")).click();	   
		driver.findElement(By.xpath("//button[.='Yes, Delete it!']")).click();		
		
	    Thread.sleep(500);	
	    System.out.println(getTooltipValidation());
	    
		String actualText3 =  getTooltipValidation();
		Assert.assertEquals(actualText3, "Warranty Tickets deleted successfully.");
	    
		driver.findElement(By.xpath("//label[.='All']")).click();
	    
	}
	
	
	
	
	
	////////////////
	
	
	
	 @Test(priority = 5)     // Taking refrence from WarrantyPage class
	    public void createAutoeskWarrantyTicket() throws InterruptedException, AWTException {
 
	        
	        WarrantyPage add = new WarrantyPage(driver);
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
  

	        Thread.sleep(15000);
	        // Click create
	        wait.until(ExpectedConditions.elementToBeClickable(add.craetewarranty)).click();

	        Thread.sleep(8000);
	        // Fill basic details
	         add.addWarrantyDetails1("automation autodesk warranty 1", "Test autodesk automation warranty Description");
	        
	        Thread.sleep(3000);
	        add.addWarrantyDetails2();             
	         
	        Thread.sleep(3000);
	        // Fill dynamic custom fields
	        add.fillMandatoryCustomFields();
	                        
	         Thread.sleep(3000);
	                   
	        add.uploadWarrantyAttachment();         
	        add.clickCreateWarrantyBtn();
	         
	         
	    }
	 
	
	
	 @Test   (priority = 6)
	    public void UpdateAutodeskWarrantyTicket() throws InterruptedException {
	    	
	    	 
	    	 AutodeskCloseoutItemPage editw = new AutodeskCloseoutItemPage(driver);
	       
	         Thread.sleep(15000);         
	        
	         driver.findElement(By.xpath("//a[@title='Edit Ticket']")).click();
	         
	         Thread.sleep(10000);  
	         
	         driver.findElement(By.xpath("//input[@formcontrolname='title']")).clear();
	         driver.findElement(By.xpath("//input[@formcontrolname='title']")).sendKeys("automation autodesk warranty 1 - updated");
	          
	         driver.findElement(By.xpath("//button[.=' Update Warranty ']")).click();
	         
	         Thread.sleep(500);	
	 	    System.out.println(getTooltipValidation());
	 	    
	 		String actualText4 =  getTooltipValidation();
	 		Assert.assertEquals(actualText4, "Warranty Ticket Updated Successfully");
	 		
	 		
	 		
	    }
	
	 
//	 
//	 
//	  @Test    (priority = 7)
//	    public void AddWorkFlow() throws InterruptedException {
//	    	
//	    	 WarrantyPage addworkflow = new WarrantyPage(driver);
//	    
//	    	
//	    	
//	    }
//	 
//	 
//	  @Test    (priority = 8)
//	    public void EditWorkflow() throws InterruptedException {
//	    	
//	    	 WarrantyPage editworkflow = new WarrantyPage(driver);
//	    
//	    	
//	    	
//	    }
//	  
//	  @Test    (priority = 9)
//	    public void UploadWorkflow() throws InterruptedException {
//	    	
//	    	 WarrantyPage uploadworkflow = new WarrantyPage(driver);
//	    
//	    	
//	    	
//	    }
//	 
//	
//	  @Test    (priority = 10)
//	    public void DeleteWorkflow() throws InterruptedException {
//	    	
//	    	 WarrantyPage deleteworhflow = new WarrantyPage(driver);
//	    
//	    	
//	    	
//	    }
//	
	
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}
