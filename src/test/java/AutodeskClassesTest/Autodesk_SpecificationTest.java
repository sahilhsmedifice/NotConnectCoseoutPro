package AutodeskClassesTest;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.specificationPage;

public class Autodesk_SpecificationTest extends GlobalData {

	
	

	
	  @Test    (priority = 1)
	    public void Autodesk_AddSpecification() throws InterruptedException {
	        Initialize();
	        LoginCredentials();
	        selectAutodeskProject();
	        
	        specificationPage add = new specificationPage(driver);	    	
	    	add.addSpecification("1234", "Test Spec");	
	         
	    	Thread.sleep(500);	
	      	System.out.println(getTooltipValidation());	    		    	
	      	String actualText1 =  getTooltipValidation();
			Assert.assertEquals(actualText1, "Specification added successfully");
	      	 	      	
	    	
	   }
	  
	  
	  
	  
	  @Test     (priority=2) 
	    public void Autodesk_EditSpecification() throws InterruptedException, AWTException {
	  	
	    	specificationPage edit = new specificationPage(driver);	
	    	    	
	    Thread.sleep(5000);	    	 
	    
	  edit.EditSpecification("Test Spec");
	  
	  System.out.println(getTooltipValidation());
	  
	  String actualText2 =  getTooltipValidation();
	  Assert.assertEquals(actualText2, "Specification updated successfully");
		
		
	  
	  }
	  
	  
	  
	  
	  @Test     (priority=3) 
	    public void Autodesk_DeleteSpecification() throws InterruptedException, AWTException {
	  	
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
	    public void Autodesk_UploadSpecification() throws InterruptedException, AWTException {
	  	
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
