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

import AutodeskClassesPage.AutodeskCloseoutSubTypePage;
import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.CloseoutSubTypePage;

public class AutodeskCloseoutSubTypeTest extends GlobalData{

	
	  @Test    (priority = 1)
	    public void Autodesk_CreateCloseoutItem_CloseoutSubType() throws InterruptedException {
	    	
	        Initialize();
	        LoginCredentials();
	        
	    	selectAutodeskProject();
//	    	((JavascriptExecutor) driver).executeScript("document.body.style.zoom='75%'");
	              
	        AutodeskCloseoutSubTypePage add = new AutodeskCloseoutSubTypePage(driver);     
			Thread.sleep(8000);
			 
		    add.clickCloseout();	   
		    Thread.sleep(4000);
		    add.gotoOmManual();	
		    Thread.sleep(4000);
			add.enterNameWithSpec("Closeout Item- OmMAnual Automation");
			
			add.enterLocationAndDescription("Test Loaction", "Test description"); 
	               
	    }  
		
		
		 
	    
			
	    @Test    (priority = 2)
		public void Autodesk_ApproveCloseoutItem_CloseoutSubType() throws Exception {
			 
	    	AutodeskCloseoutSubTypePage status = new AutodeskCloseoutSubTypePage(driver);  
			 				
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
				
	//	    driver.findElement(By.xpath("//button[.='Choose Files']")).click();

			Thread.sleep(3000);
			
		    UploadFileRobot();		    
	//	    uploadFile();
		    
		    
				    		     
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 
		    WebElement approveElement = wait.until(
		        ExpectedConditions.visibilityOf(status.getApproveStatus())
		    );	
		    String actualText = approveElement.getText().trim();	   
		    Assert.assertEquals(actualText, "Approved");  	    		 	
		    Thread.sleep(10000);
		    
		}
			
			
			
			
			
	    @Test(priority = 3)
		public void Autodesk_RejectCloseoutItem_CloseoutSubType() throws InterruptedException {
		
	    	AutodeskCloseoutSubTypePage reject = new AutodeskCloseoutSubTypePage(driver);
		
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
		public void Autodesk_AddComments_CloseoutSubType() throws InterruptedException {
			
			AutodeskCloseoutSubTypePage comment = new AutodeskCloseoutSubTypePage(driver);
			Thread.sleep(5000);
			comment.enterText("script comment 1");
			// need to add implicit wait till 
			Thread.sleep(1000);
			System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
//			getCommentValidation
			 
			String actualText2 =  getTooltipValidation();
			Assert.assertEquals(actualText2, "Comment added successfully.");			
			
		}
		
		 
		

		@Test(priority = 5)
		public void Autodesk_UpdateCloseoutItem_CloseoutSubType() throws InterruptedException {

			AutodeskCloseoutSubTypePage edit = new AutodeskCloseoutSubTypePage(driver);
		    Thread.sleep(5000);
		    
		    
		    WebElement editBtn = edit.clickEditBtn();

		    ((JavascriptExecutor) driver).executeScript(
		        "arguments[0].scrollIntoView({block:'center'});",
		        editBtn
		    );

		    editBtn.click();
		    
		    
			edit.enterItemAndDescription("Closeout Item- OmMAnual Automation - Updated", "Description Testing ");						
			
			Thread.sleep(30000);				    		 		
			String actualText2 = driver.findElement(By.xpath("//h4[@class='title']")).getText();				
			System.out.println(actualText2);			
			Assert.assertEquals(actualText2, "Closeout Item- OmMAnual Automation - Updated");			  					
			Thread.sleep(5000);
  
			
			
		}
		
		 
//		deleteBtn
		
		
		
		@Test  (priority = 6)
		public void Autodesk_deleteCloseoutItem_CloseoutSubType() throws InterruptedException {
			
			AutodeskCloseoutSubTypePage delete = new AutodeskCloseoutSubTypePage(driver);
					  	  
			  WebElement deletebtn = delete.deleteBtn();

			    ((JavascriptExecutor) driver).executeScript(
			        "arguments[0].scrollIntoView({block:'center'});",
			        deletebtn
			    );
			    
			    deletebtn.click();
			    			  
			  delete.deleteCloseout();
			  
			  
			  
			  Thread.sleep(5000);							 
				driver.close();
			
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
