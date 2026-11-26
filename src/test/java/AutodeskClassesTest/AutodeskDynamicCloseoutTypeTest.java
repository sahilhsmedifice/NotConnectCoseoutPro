package AutodeskClassesTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import AutodeskClassesPage.AutodeskDynamicCloseoutTypePage;
import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.DynamicCloseoutTypePage;

public class AutodeskDynamicCloseoutTypeTest extends GlobalData{

	
	

    @Test    (priority = 1)
    public void Autodesk_CreateCloseoutItem_DynamicType() throws InterruptedException {
    	
        Initialize();
        LoginCredentials();
        selectAutodeskProject();   
        
  //      ((JavascriptExecutor) driver).executeScript("document.body.style.zoom='75%'");      
        
        AutodeskDynamicCloseoutTypePage add = new AutodeskDynamicCloseoutTypePage(driver);     
		Thread.sleep(8000);
		 
		add.gotoCloseoutSetting();
		
		Thread.sleep(5000);
		 add.addCloseoutType("DynamicTypeAutomation");
		 Thread.sleep(5000);
		 ((JavascriptExecutor) driver).executeScript("document.body.style.zoom='75%'");  
		 Thread.sleep(3000);
		 add.gotoDynamicCloseoutType();
		 Thread.sleep(8000);
		add.enterNameWithSpec("Closeout Item- DynamicType Automation");			
	    add.enterLocationAndDescription("Test Loaction", "Test description"); 
		
	    
    }  

	
	 
    
	
    @Test    (priority = 2)
	public void Autodesk_ApproveCloseoutItem_DynamicType() throws Exception {
		 
    	AutodeskDynamicCloseoutTypePage status = new AutodeskDynamicCloseoutTypePage(driver);  
		 				
		Thread.sleep(5000);
		 
		String desiredCloseoutName = "Closeout Item- DynamicType Automation";          // always check name add and edit should same
		List<WebElement> closeouts = status.getCloseoutList();

		for (int i = 0; i < closeouts.size(); i++) {
			WebElement closeout = closeouts.get(i);
			String ItemName = closeout.getText();
			if (ItemName.contains(desiredCloseoutName)) {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", closeout);
				Thread.sleep(3000);

				closeout.click();
				break;
			}
		}			 
		 
	 
		
		WebElement chooseFiles = driver.findElement(By.xpath("//button[.='Choose Files']"));

		((JavascriptExecutor) driver).executeScript(
		    "arguments[0].scrollIntoView({block:'center'});",
		    chooseFiles
		);

		Thread.sleep(3000);
		chooseFiles.click();						

		Thread.sleep(1000);
		
	    UploadFileRobot();
//		uploadFile();
	    
			    		     
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
 
	    WebElement approveElement = wait.until(
	        ExpectedConditions.visibilityOf(status.getApproveStatus())
	    );	
	    String actualText = approveElement.getText().trim();	   
	    Assert.assertEquals(actualText, "Approved");  	    		 	
	    Thread.sleep(10000);
	    
	}
		
		
		
		
		
    @Test(priority = 3)
	public void Autodesk_RejectCloseoutItem_DynamicType() throws InterruptedException {
	
    	AutodeskDynamicCloseoutTypePage reject = new AutodeskDynamicCloseoutTypePage(driver);
	
	      reject.clickReject();
	
		 Thread.sleep(8000);
		 
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 
		 WebElement rejectElement = wait.until(
			        ExpectedConditions.visibilityOf(reject.getRejectStatus())
			    );	
			    String actualText = rejectElement.getText().trim();
			   
			    Assert.assertEquals(actualText, "Rejected"); 		   
	            
	}
    
     
      
    
	
	
	@Test (priority = 4)
	public void Autodesk_AddComments_DynamicType() throws InterruptedException {
		
		AutodeskDynamicCloseoutTypePage comment = new AutodeskDynamicCloseoutTypePage(driver);
//		Thread.sleep(3000);
		((JavascriptExecutor) driver).executeScript("document.body.style.zoom='75%'");
		Thread.sleep(5000);
		comment.enterText("script comment 1");
		// need to add implicit wait till 
		Thread.sleep(1000);
		System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());		 
//		getCommentValidation		 
		String actualText2 =  getTooltipValidation();
		Assert.assertEquals(actualText2, "Comment added successfully.");			
		
	}
	
	 
	

	@Test(priority = 5)
	public void Autodesk_UpdateCloseoutItem__DynamicType() throws InterruptedException {

		AutodeskDynamicCloseoutTypePage edit = new AutodeskDynamicCloseoutTypePage(driver);
	    Thread.sleep(5000);
	    
	    
	    WebElement editBtn = edit.clickEditBtn();

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});",
	        editBtn
	    );

	    editBtn.click();
	    	    
		edit.enterItemAndDescription("Closeout Item- DynamicType Automation - Updated", "Description Testing ");			
		Thread.sleep(1000);				    		
		
		Thread.sleep(30000);				    		 		
		String actualText2 = driver.findElement(By.xpath("//h4[@class='title']")).getText();				
		System.out.println(actualText2);			
		Assert.assertEquals(actualText2, "Closeout Item- DynamicType Automation - Updated");			  					
		Thread.sleep(5000);
		
		
		
		
		
		
		
		
	}
	
	
	
//	deleteBtn
	
	
	
	@Test  (priority = 6)
	public void Autodesk_deleteCloseoutItem_DynamicType() throws InterruptedException {
		
		AutodeskDynamicCloseoutTypePage delete = new AutodeskDynamicCloseoutTypePage(driver);
				  	  
		  WebElement deletebtn = delete.deleteBtn();

		    ((JavascriptExecutor) driver).executeScript(
		        "arguments[0].scrollIntoView({block:'center'});",
		        deletebtn
		    );
		    
		    deletebtn.click();
		    			  
		  delete.deleteCloseout();
		  Thread.sleep(3000);
	 	  
		  
		  driver.navigate().refresh();
		  Thread.sleep(10000);
		  
		  
		  delete.gotoCloseoutSetting();		  
		  Thread.sleep(3000);		  
		  delete.deleteCloseoutType();
		  
		  
		  
		  
			Thread.sleep(5000);	
			driver.close();
		
	}
	
		
	
	
	
	
	
	 
	
	
	
}
