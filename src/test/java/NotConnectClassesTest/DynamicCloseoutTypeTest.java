package NotConnectClassesTest;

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
import NotConnectClassesPage.CloseoutSubTypePage;
import NotConnectClassesPage.DynamicCloseoutTypePage;

public class DynamicCloseoutTypeTest extends GlobalData{
	
	

    @Test    (priority = 1)
    public void CreateCloseoutItem_DynamicType() throws InterruptedException {
    	
        Initialize();
        LoginCredentials();
        selectProject();        
              
        DynamicCloseoutTypePage add = new DynamicCloseoutTypePage(driver);     
		Thread.sleep(5000);
		 
		add.gotoCloseoutSetting();
		
		Thread.sleep(5000);
		 add.addCloseoutType("DynamicTypeAutomation");
		 Thread.sleep(5000);
		 ((JavascriptExecutor) driver).executeScript("document.body.style.zoom='75%'");
		 Thread.sleep(5000);
		 add.gotoDynamicCloseoutType();
		 
		 Thread.sleep(8000);
				
		add.enterNameWithSpec("Closeout Item- DynamicType Automation");			
	    add.enterLocationAndDescription("Test Loaction", "Test description"); 
		
	    
    }  

	
	 
    
	
    @Test    (priority = 2)
	public void ApproveCloseoutItem_DynamicType() throws Exception {
		 
    	DynamicCloseoutTypePage status = new DynamicCloseoutTypePage(driver);  
		 				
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
			
		Thread.sleep(2000);
	 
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
	public void RejectCloseoutItem_DynamicType() throws InterruptedException {
	
    	DynamicCloseoutTypePage reject = new DynamicCloseoutTypePage(driver);
	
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
	public void AddComments_DynamicType() throws InterruptedException {
		
		DynamicCloseoutTypePage comment = new DynamicCloseoutTypePage(driver);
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
	public void UpdateCloseoutItem__DynamicType() throws InterruptedException {

		DynamicCloseoutTypePage edit = new DynamicCloseoutTypePage(driver);
	    Thread.sleep(5000);
	    
	    
	    WebElement editBtn = edit.clickEditBtn();

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});",
	        editBtn
	    );

	    editBtn.click();
	    
	    Thread.sleep(2000);    
	    
		edit.enterItemAndDescription("Closeout Item- DynamicType Automation - Updated", "Description Testing ");
		

		Thread.sleep(30000);				    		 		
		String actualText2 = driver.findElement(By.xpath("//h4[@class='title']")).getText();				
		System.out.println(actualText2);			
		Assert.assertEquals(actualText2, "Closeout Item- DynamicType Automation - Updated");			  					
		Thread.sleep(5000);
		
		
		
		
	}
	
	
	
//	deleteBtn
	
	
	
	@Test  (priority = 6)
	public void deleteCloseoutItem_DynamicType() throws InterruptedException {
		
		DynamicCloseoutTypePage delete = new DynamicCloseoutTypePage(driver);
				  	  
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







