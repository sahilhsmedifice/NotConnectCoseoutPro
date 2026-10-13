package NotConnectClassesTest;

import java.awt.AWTException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.CloseoutPage;
import NotConnectClassesPage.CloseoutSubTypePage;

public class CloseoutSubTypeTest extends GlobalData{



    @Test    (priority = 1)
    public void CreateCloseoutItem_CloseoutSubType() throws InterruptedException {
    	
        Initialize();
        LoginCredentials();
        selectProject();        
              
        CloseoutSubTypePage add = new CloseoutSubTypePage(driver);     
		Thread.sleep(5000);
		 
	    add.clickCloseout();	   
	    add.gotoOmManual();		
		add.enterNameWithSpec("Closeout Item- OmMAnual Automation");
		
		add.enterLocationAndDescription("Test Loaction", "Test description"); 
               
    }  
	
	
	
	 
    
    // validate location, contractor status 
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
		
    @Test    (priority = 2)
	public void ApproveCloseoutItem_CloseoutSubType() throws InterruptedException, AWTException {
		 
    	 CloseoutSubTypePage status = new CloseoutSubTypePage(driver);  
		 				
		Thread.sleep(5000);
		 
		String desiredCloseoutName = "Closeout Item- OmMAnual Automation";          // always check name add and edit should same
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
			
	    driver.findElement(By.xpath("//button[.='Choose Files']")).click();
	    UploadFileRobot();
			    		     
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
 
	    WebElement approveElement = wait.until(
	        ExpectedConditions.visibilityOf(status.getApproveStatus())
	    );	
	    String actualText = approveElement.getText().trim();	   
	    Assert.assertEquals(actualText, "Approved");  	    		 	
	    Thread.sleep(10000);
	    
	}
		
		
		
		
		
    @Test(priority = 3)
	public void RejectCloseoutItem_CloseoutSubType() throws InterruptedException {
	
    	CloseoutSubTypePage reject = new CloseoutSubTypePage(driver);
	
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
	public void AddComments_CloseoutSubType() throws InterruptedException {
		
		CloseoutSubTypePage comment = new CloseoutSubTypePage(driver);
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
	public void UpdateCloseoutItem_CloseoutSubType() throws InterruptedException {

		CloseoutSubTypePage edit = new CloseoutSubTypePage(driver);
	    Thread.sleep(5000);
	    
	    
	    WebElement editBtn = edit.clickEditBtn();

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});",
	        editBtn
	    );

	    editBtn.click();
	    
	    
		edit.enterItemAndDescription("Closeout Item- OmMAnual Automation - Updated", "Description Testing ");			
		Thread.sleep(1000);				    
	    		    
		System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());			
		String actualText2 = getTooltipValidation();
		Assert.assertEquals(actualText2, "Closeout Item Updated Successfully.");
			  					
		Thread.sleep(5000);
	}
	
	
	
//	deleteBtn
	
	
	
	@Test  (priority = 6)
	public void deleteCloseoutItem_CloseoutSubType() throws InterruptedException {
		
		CloseoutSubTypePage delete = new CloseoutSubTypePage(driver);
				  	  
		  WebElement deletebtn = delete.deleteBtn();

		    ((JavascriptExecutor) driver).executeScript(
		        "arguments[0].scrollIntoView({block:'center'});",
		        deletebtn
		    );
		    
		    deletebtn.click();
		    			  
		  delete.deleteCloseout();
		  Thread.sleep(5000);
		
		   
		
	}
	
		
		
		  
	
	
	
	
	
	
	
	
}
