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
import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.CloseoutPage;

public class CloseoutTest extends GlobalData{
	
	
	  
	
	@Test(priority = 1)	
	public void ImportCloseoutItems() throws InterruptedException {

		Initialize();
		LoginCredentials();
		selectProject();

		AutodeskCloseoutItemPage Import = new AutodeskCloseoutItemPage(driver);
	
		Import.gotoCloseoutTab();	
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(8000);
		Import.openImportModal();
		Import.importCloseoutExcel2();
		
		Thread.sleep(3000);
		Import.clickUploadFile();	 
		Thread.sleep(3000);
	 	
		Import.selectOmManual();
		Import.selectAsBuild();
		Import.uploadCloseout();
				
		System.out.println(getTooltipValidation());
		
		String actualText1 =  getTooltipValidation();
		Assert.assertEquals(actualText1, "Imported excel file updated successfully");
	
	
	}
	
	
 
	
	
	@Test(priority = 2)	
	public void BulkEditCloseoutItem() throws InterruptedException {
	
	
		AutodeskCloseoutItemPage BulKEdit = new AutodeskCloseoutItemPage(driver);
		Thread.sleep(5000);	
	    
	    WebElement selectAll = driver.findElement(
	        By.xpath("//th[@psortablecolumn='specSectionCombined']//input[@type='checkbox']")
	    );
	    
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", selectAll
	    );

	    Thread.sleep(2000);			  	 
				 	
		driver.findElement(By.xpath("//li[@ngbtooltip='Edit']")).click();	
		driver.findElement(By.xpath("//span[.='Select Type']")).click();	
		driver.findElement(By.xpath("//li[@aria-label='Warranties']")).click();		
		driver.findElement(By.xpath("//button[.='Submit']")).click();
		Thread.sleep(500);	
		System.out.println(getTooltipValidation());
		 
	
	}
	
	
	
	
	
	@Test(priority = 3)	
	public void BulkDeleteCloseoutItem() throws InterruptedException {
	
	
		AutodeskCloseoutItemPage BulkDelete = new AutodeskCloseoutItemPage(driver);
		Thread.sleep(5000);	
	    
	    WebElement selectAll = driver.findElement(
	        By.xpath("//th[@psortablecolumn='specSectionCombined']//input[@type='checkbox']")
	    );
	    
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", selectAll
	    );

	    Thread.sleep(2000);			  	 
		 
	    driver.findElement(By.xpath("//li[@ngbtooltip='Delete']")).click();	
	    driver.findElement(By.xpath("//button[.='Yes, delete it!']")).click();	
	    Thread.sleep(500);	
	    System.out.println(getTooltipValidation());
	    
	}
	
	
	
	
	
	@Test(priority = 4)	
	public void BulkPermanentDeleteCloseoutItem() throws InterruptedException {
	
	
		AutodeskCloseoutItemPage BulkPDelete = new AutodeskCloseoutItemPage(driver);
		Thread.sleep(3000);	
		
		driver.findElement(By.id("archiveCloseoutItems")).click();
		Thread.sleep(2000);	
	    
	    WebElement selectAll = driver.findElement(
	        By.xpath("//th[@psortablecolumn='specSectionCombined']//input[@type='checkbox']")
	    );
	    
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", selectAll
	    );

	    Thread.sleep(2000);			  	 
		 
	    driver.findElement(By.xpath("//li[@ngbtooltip='Delete']")).click();	
	    driver.findElement(By.xpath("//button[.='Yes, delete it!']")).click();	
	    Thread.sleep(500);	
	    System.out.println(getTooltipValidation());
	    
	}
	
	 
	
    @Test    (priority = 5)
    public void CreateCloseoutItem() throws InterruptedException {
//        Initialize();
//        LoginCredentials();
//        selectProject();        
              
        CloseoutPage add = new CloseoutPage(driver);
        
		Thread.sleep(5000);
		 
		driver.findElement(By.xpath("//a[.='Items ']")).click();
		Thread.sleep(3000);
		
		// enter name and spec
		add.enterNameWithSpec("Automation Closeout 1");
		add.submitTypeAndDate();
               
    }  
    

    
		@Test    (priority = 6)
		public void ApproveCloseoutItem() throws InterruptedException, AWTException {
			 
			CloseoutPage status = new CloseoutPage(driver);
			 				
			Thread.sleep(5000);
			 
			String desiredCloseoutName = "Automation Closeout 1";                             // always check name add and edit should same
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
			
//			driver.findElement(By.cssSelector("ngx-dropzone input[type='file']")).sendKeys("C:\\File Types\\blank pdf.pdf");
		    		     
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 
		    WebElement approveElement = wait.until(
		        ExpectedConditions.visibilityOf(status.getApproveStatus())
		    );	
		    String actualText = approveElement.getText().trim();
		   
		    Assert.assertEquals(actualText, "Approved");  
		    		 	
		    Thread.sleep(10000);
		}
		
	 
		
		
		
		@Test(priority = 7)
		public void RejectCloseoutItem() throws InterruptedException {
		
			 CloseoutPage reject = new CloseoutPage(driver);
		
		      reject.clickReject();
		
			 Thread.sleep(8000);
			 
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			 
			 WebElement rejectElement = wait.until(
				        ExpectedConditions.visibilityOf(reject.getRejectStatus())
				    );	
				    String actualText = rejectElement.getText().trim();
				   
				    Assert.assertEquals(actualText, "Rejected"); 		   
		            
		}
		
		
		@Test (priority = 8)
		public void AddComments() throws InterruptedException {
			
			CloseoutPage comment = new CloseoutPage(driver);
			Thread.sleep(5000);
			comment.enterText("script comment 1");
			// need to add implicit wait till 
			Thread.sleep(1000);
			System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
//			getCommentValidation
			 
			String actualText2 =  getTooltipValidation();
			Assert.assertEquals(actualText2, "Comment added successfully.");			
			
		}
		
		 
		
	
		@Test(priority = 9)
		public void UpdateCloseoutItem() throws InterruptedException {

		    CloseoutPage edit = new CloseoutPage(driver);
		    Thread.sleep(5000);
		    
		    
		    WebElement editBtn = edit.clickEditBtn();

		    ((JavascriptExecutor) driver).executeScript(
		        "arguments[0].scrollIntoView({block:'center'});",
		        editBtn
		    );

		    editBtn.click();
		    
		    
			edit.enterItemAndDescription("Automation Closeout 1-Updated", "Description Testing ");			
			Thread.sleep(1000);				    
		    		    
			System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());			
			String actualText2 = getTooltipValidation();
			Assert.assertEquals(actualText2, "Closeout Item Updated Successfully.");
				  					
			Thread.sleep(5000);
		}
		
		
		
	//	deleteBtn
		
		
		
		@Test  (priority = 10)
		public void deleteCloseoutItem() throws InterruptedException {
			
			  CloseoutPage delete = new CloseoutPage(driver);
			
			  
			  
			  WebElement deletebtn = delete.deleteBtn();

			    ((JavascriptExecutor) driver).executeScript(
			        "arguments[0].scrollIntoView({block:'center'});",
			        deletebtn
			    );
			    
			    deletebtn.click();
			    			  
			  delete.deleteCloseout();
			  Thread.sleep(5000);
			
			 
			
			 
			
		}
		
		  
		

		@Test  (priority = 11)
		public void RestoreCloseoutItem() throws InterruptedException {
			
			  CloseoutPage restore = new CloseoutPage(driver);
			 
			  
			restore.archiveCloseout();
			Thread.sleep(1000);
			System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());			
			String actualText3 = getTooltipValidation();
			Assert.assertEquals(actualText3, "Closeout Item Restored Successfully.");
			
			Thread.sleep(1000);
			  driver.close(); 
			
		}
		
		
		
		
		
		
		
		
		 
	 
	
}











