package NotConnectClassesTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.Warranty2Page;
import NotConnectClassesPage.WarrantyPage;

public class Warranty2Test extends GlobalData{
 
	 
	 
	  @Test    (priority = 1)
	    public void CreateWarrantywithWorkflowassign() throws InterruptedException {
	    		    	 
	         Initialize();
	         LoginCredentials();
	         selectProject();	         
	          
	         	
	         WarrantyPage add = new WarrantyPage(driver);
	         Warranty2Page add2 = new Warranty2Page(driver);
	         
	         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	         Thread.sleep(3000);	         
	                
	         // Open warranty module
	         wait.until(ExpectedConditions.elementToBeClickable(add.Warrantticket)).click();
	         
	         Thread.sleep(5000);
	         // Click create
	         wait.until(ExpectedConditions.elementToBeClickable(add.craetewarranty)).click();

	         Thread.sleep(8000);
	         // Fill basic details
	          add.addWarrantyDetails1("automation warranty 2", "Test automation warranty Description");
	         
	         Thread.sleep(3000);
	         add.addWarrantyDetails2();             
	          
	         Thread.sleep(3000);
	         // Fill dynamic custom fields
	         add.fillMandatoryCustomFields();
	                         
	          Thread.sleep(3000);	             
	         
	         add.uploadWarrantyAttachment();	         
	         
	         add2.clickNextBtn();	         
	         add2.crreateWorkflow();
	         
	         add.clickCreateWarrantyBtn();
	         	        
	    	
	    }

    	
	
	@Test ( priority = 2)
	public void WarrantyTicketDisplayedOnOpenTAb() throws InterruptedException {
		
		 Warranty2Page open = new Warranty2Page(driver);
		
		open.gotoOpenTab();		
		
		System.out.println(open.getWarrantyName());
		String actualText = open.getWarrantyName();
		Assert.assertEquals(actualText, "automation warranty 2");	 			
		open.clickWarranty();
		
		
	}
	
	
	@Test ( priority = 3)
	public void VerifyWarratyDisplayedInProgressStatus() throws InterruptedException {
		
		Warranty2Page Inprogress = new Warranty2Page(driver);		 
		 
		System.out.println(Inprogress.getWarrantyStatus());
		String actualText = Inprogress.getWarrantyStatus();
		Assert.assertEquals(actualText, "In Progress");	 			
		 		
		
	}
	
	
	
	
	@Test ( priority = 4)
	public void UploadWarrantyWorkFlow() throws InterruptedException {
		
		Warranty2Page uploadworkflow = new Warranty2Page(driver);		 
		
		
// code to scroll page till element found	
		
		WebElement add = driver.findElement(By.xpath("//button[.='Add + ']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", add);
		
		uploadworkflow.uploadWarrantyWorkflow("Test workflowDescription");
		 
		
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Testing Data\\blank pdf.pdf");
		
		uploadworkflow.clickSubmitWorkflow();
		
//		System.out.println(Inprogress.getWarrantyStatus());
//		String actualText = Inprogress.getWarrantyStatus();
//		Assert.assertEquals(actualText, "In Progress");	 			
		 		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		 
		
		
	 
		
		// edit workflow
		
		// delete workflow
		
		// add workflow from detail page , verify status, upload and verify status, delete workflow attachment and verify status, delete attachment and verify status
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
