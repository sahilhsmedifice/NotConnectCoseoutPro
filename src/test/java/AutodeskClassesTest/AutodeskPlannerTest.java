package AutodeskClassesTest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import AutodeskClassesPage.AutodeskPlannerPage;
import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.PlannerPage;

public class AutodeskPlannerTest extends GlobalData{

	
	
	
	

	 @Test(priority = 1)
	    public void Autodesk_createChecklist() throws InterruptedException {

	        Initialize();
	        LoginCredentials();	     
	        selectAutodeskProject();
	        	      	      
	        AutodeskPlannerPage createtask = new AutodeskPlannerPage(driver);
	   	        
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
	public void Autodesk_editChecklist() throws InterruptedException {
		
		
		AutodeskPlannerPage edittask = new AutodeskPlannerPage(driver);
 	        
		   Thread.sleep(5000);
		   
		   edittask.clickEdit();
		   Thread.sleep(3000);
		   edittask.editChecklist("testing description");
		    				   
		   System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 			 
			String actualText2 =  getTooltipValidation();
			Assert.assertEquals(actualText2, "Checklist updated successfully");	
		   
		   

		
	}
	
	
	
	@Test (priority = 3)
	public void Autodesk_commentsChecklist() throws InterruptedException {
		
		
		AutodeskPlannerPage addcomment = new AutodeskPlannerPage(driver);
 	        
		
		
		   Thread.sleep(3000);		    
		   
		   addcomment.clickComment();
		   Thread.sleep(2000);	
		   addcomment.addTaskComment("automation comment text");
		    

	}
	 
	 
	 
	 
	
	

	@Test (priority = 4)
	public void Autodesk_deleteChecklist() throws InterruptedException {
		
		
		AutodeskPlannerPage deletechecklist = new AutodeskPlannerPage(driver);
 	        
		   Thread.sleep(5000);		 
  
		   deletechecklist.clickdelete();
		   deletechecklist.deleteChecklist();
		    
		   System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
			String actualText3 =  getTooltipValidation();
			Assert.assertEquals(actualText3, "Delete checklist item");			   
		   
			Thread.sleep(2000);	 
		   		   
	}
	
	
	
	
	
	
	
	@Test (priority = 5)
	public void Autodesk_createTask() throws InterruptedException {
		
		
		AutodeskPlannerPage createtask = new AutodeskPlannerPage(driver);
 	        
		   Thread.sleep(5000);		    
		  
		   createtask.gotoTaskTab();
		    
          createtask.craeteTask("AutomationTask2");		             
		   
		   System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
			String actualText4 =  getTooltipValidation();
			Assert.assertEquals(actualText4, "Task created successfully.");	
		   		   
		  
	}
	
	
	@Test (priority = 6)
	public void Autodesk_UpdateTask() throws InterruptedException {
		
		
		AutodeskPlannerPage updatetask = new AutodeskPlannerPage(driver);
 	        
		   Thread.sleep(5000);		    
		   
		   updatetask.updateTask("AutomationTask2");
		    		   
		   System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
			String actualText5 =  getTooltipValidation();
			Assert.assertEquals(actualText5, "Task updated successfully.");	
		   		    
		   
		   
	}
	
	
	
	
	@Test (priority = 7)
	public void Autodesk_CommentsTasks() throws InterruptedException {
		
		
		AutodeskPlannerPage addtaskcomment = new AutodeskPlannerPage(driver);  	        
		   Thread.sleep(3000);				   
		   addtaskcomment.enterTaskComment("automantion task comment");

	}
	
	
	
	
	@Test (priority = 8)
	public void Autodesk_DeleteTask() throws InterruptedException {
		
		
		AutodeskPlannerPage deletetask = new AutodeskPlannerPage(driver);
 	        
		   Thread.sleep(5000);		    
		   deletetask.deleteTask();
		    
		   System.out.println(driver.findElement(By.cssSelector(".swal2-title")).getText());
			 
			String actualText6 =  getTooltipValidation();
			Assert.assertEquals(actualText6, "Delete Task");			   
		   			 
		   		   
			
			Thread.sleep(5000);	
			driver.close();
			
			
			
	}
	
	
	 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
