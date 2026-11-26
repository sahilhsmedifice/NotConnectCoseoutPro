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
import NotConnectClassesPage.PlannerPage;

public class PlannerTest extends GlobalData{

	
	 @Test(priority = 1)
	    public void createChecklist() throws InterruptedException {

	        Initialize();
	        LoginCredentials();	     
	        selectProject();
	        	      	      
	        PlannerPage createtask = new PlannerPage(driver);
	   	        
	        createtask.clickPlanner();
	        Thread.sleep(2000);
	        createtask.createChecklist1("Test Automation Checklist", "Test Automation Task");
	        Thread.sleep(3000);
	        createtask.assignUser();
	        Thread.sleep(2000);
	        createtask.selectDateandCraeteChecklist();
	        
	        System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
			String actualText1 =  getTooltipValidation();
			Assert.assertEquals(actualText1, "Checklist created successfully");
	       
	        
			 

	    }
	
	
	@Test (priority = 2)
	public void editChecklist() throws InterruptedException {
		
		
		   PlannerPage edittask = new PlannerPage(driver);
  	        
		   Thread.sleep(5000);
		   edittask.editChecklist("testing description");
		    				   
		   System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 			 
			String actualText2 =  getTooltipValidation();
			Assert.assertEquals(actualText2, "Checklist updated successfully");	
		   
		   

		
	}
	
	
	
	@Test (priority = 3)
	public void commentsChecklist() throws InterruptedException {
		
		
		   PlannerPage addcomment = new PlannerPage(driver);
  	        
		   Thread.sleep(3000);		    
		   addcomment.addTaskComment("automation comment text");
		    
 
	}
	 
	 
	 
	 
	
	

	@Test (priority = 4)
	public void deleteChecklist() throws InterruptedException {
		
		
		   PlannerPage deletechecklist = new PlannerPage(driver);
  	        
		   Thread.sleep(5000);		    
		   deletechecklist.deleteChecklist();
		    
		   System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
			String actualText3 =  getTooltipValidation();
			Assert.assertEquals(actualText3, "Delete checklist item");			   
		   
			Thread.sleep(2000);	 
		   		   
	}
	
	
	
	
	
	
	
	@Test (priority = 5)
	public void createTask() throws InterruptedException {
		
		
		   PlannerPage createtask = new PlannerPage(driver);
  	        
		   Thread.sleep(5000);		    
		  
		   createtask.gotoTaskTab();
		    
           createtask.craeteTask("AutomationTask2");		             
		   
		   System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
			String actualText4 =  getTooltipValidation();
			Assert.assertEquals(actualText4, "Task created successfully.");	
		   		   
		 
 
		   
	}
	
	
	@Test (priority = 6)
	public void UpdateTask() throws InterruptedException {
		
		
		   PlannerPage updatetask = new PlannerPage(driver);
  	        
		   Thread.sleep(5000);		    
		   
		   updatetask.updateTask("AutomationTask2");
		    		   
		   System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
			String actualText5 =  getTooltipValidation();
			Assert.assertEquals(actualText5, "Task updated successfully.");	
		   		    
		   
		   
	}
	
	
	
	
	@Test (priority = 7)
	public void CommentsTasks() throws InterruptedException {
		
		
		   PlannerPage addtaskcomment = new PlannerPage(driver);  	        
		   Thread.sleep(3000);				   
		   addtaskcomment.enterTaskComment("automantion task comment");
 
	}
	
	
	
	
	@Test (priority = 8)
	public void DeleteTask() throws InterruptedException {
		
		
		   PlannerPage deletetask = new PlannerPage(driver);
  	        
		   Thread.sleep(5000);		    
		   deletetask.deleteTask();
		    
		   System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
			String actualText6 =  getTooltipValidation();
			Assert.assertEquals(actualText6, "Delete Task");			   
		   			 
		   		   
			
			Thread.sleep(5000);	
			driver.close();
			
			
			
	}
	
	
	 
	
	
	 
	
}







