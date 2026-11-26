package NotConnectClassesTest;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.specificationPage;

public class specificationTest extends GlobalData {

	
	
	  @Test    (priority = 1)
	    public void AddSpecification() throws InterruptedException {
	        Initialize();
	        LoginCredentials();
	        selectProject();
	        
	        specificationPage add = new specificationPage(driver);	    	
	    	add.addSpecification("1234", "Test Spec");	
	         
	    	Thread.sleep(500);	
	      	System.out.println(getTooltipValidation());	    		    	
	      	String actualText1 =  getTooltipValidation();
			Assert.assertEquals(actualText1, "Specification added successfully");
	      	 	      	
	    	
	   }
	  
	  
	  
	  
	  @Test     (priority=2) 
	    public void EditSpecification() throws InterruptedException, AWTException {
	  	
	    	specificationPage edit = new specificationPage(driver);	
	    	    	
	    Thread.sleep(5000);	    	 
	    
	  edit.EditSpecification("Test Spec");
	  
	  System.out.println(getTooltipValidation());
	  
	  String actualText2 =  getTooltipValidation();
	  Assert.assertEquals(actualText2, "Specification updated successfully");
		
		
	  
	  }
	  
	  
	  
	  
	  @Test     (priority=3) 
	    public void DeleteSpecification() throws InterruptedException, AWTException {
	  	
	    	specificationPage delete = new specificationPage(driver);	
	    	    	
	    Thread.sleep(5000);	    	 
	    
	   delete.deleteSpec();
	   Thread.sleep(500);
	   
	   
	   System.out.println(getTooltipValidation());
	   
	   String actualText3 =  getTooltipValidation();
	   Assert.assertEquals(actualText3, "Specification deleted successfully.");
	   
	   
	   Thread.sleep(3000);	 
	   driver.navigate().refresh();
	   Thread.sleep(3000);
	   
	   
	  
	  }
	   
	   
	  
	    
  
	    
	    @Test     (priority=4) 
	    public void UploadSpecification() throws InterruptedException, AWTException {
	  	
	    	specificationPage upload = new specificationPage(driver);	
	    	    	
	    Thread.sleep(5000);		    	    	
	    upload.addSpecification("1234", "Test Spec");	    
	    Thread.sleep(3000);    	    
	    upload.uploadspec();	    		    	     	
        Thread.sleep(2000);			   
        driver.findElement(By.cssSelector("ngx-dropzone input[type='file']")).sendKeys("C:\\File Types\\blank pdf.pdf");             	    	    
		upload.clickSave();
		
		Thread.sleep(500);
		System.out.println(getTooltipValidation());		
		String actualText4 =  getTooltipValidation();
		Assert.assertEquals(actualText4, "File uploaded successfully");
		
		Thread.sleep(5000);	   
		
		  driver.close();
		
	    }
	    
 
	    
	    
	    

}    	
	    	
	    	
	     	 
	     
	
	     
	
	