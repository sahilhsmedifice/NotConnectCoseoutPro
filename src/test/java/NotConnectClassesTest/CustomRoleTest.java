package NotConnectClassesTest;

import org.testng.Assert;
import org.testng.annotations.Test;
import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.CustomRolePage;

public class CustomRoleTest extends GlobalData{

	
	

	  @Test    (priority = 1)
	    public void Autodesk_CreateCustomRole() throws InterruptedException {
	    		    	 
	         Initialize();
	         LoginCredentials();
	         selectProject();	        
	
	
	         CustomRolePage addrole = new CustomRolePage(driver);
	         Thread.sleep(3000);
	         addrole.gotoUserPermissionTab();
	         Thread.sleep(3000);
	         addrole.createRole("TestRoleAutomation");
	         
	        Thread.sleep(500);
	     	System.out.println(getTooltipValidation());			
			String actualText1 =  getTooltipValidation();
			Assert.assertEquals(actualText1, "New role name added successfully");
	         
	         
          // Role has been removed successfully !
	         
	         Thread.sleep(3000);

	 
	  }
	
	
	

	  @Test    (priority = 2)
	    public void Autodesk_CreateDuplicateRole() throws InterruptedException {
	    		    	 
	      
		  CustomRolePage duplicaterole = new CustomRolePage(driver);
	          
	         duplicaterole.createDuplicateRole("TestRoleAutomation");	         
	         	         
	            Thread.sleep(500);
		     	System.out.println(getTooltipValidation());			
				String actualText1 =  getTooltipValidation();
				Assert.assertEquals(actualText1, "Role Already Exists.");
	         	         
//	         Role Already Exists.
	         
	         Thread.sleep(3000);	       	         
	         driver.navigate().refresh();	         
	         Thread.sleep(10000);
	         
	 
	  }
	  
	  
	  // verify new add role displyed on role list dropdown
	  
	  
	  
	  
	  @Test    (priority = 3)
	    public void Autodesk_VerifyNewAddedRole() throws InterruptedException {
	    		    	 
	      
		  CustomRolePage roles = new CustomRolePage(driver);
	          
	      Thread.sleep(3000);
	      roles.OpenRoleList();
	      Thread.sleep(3000);
	      
	      roles.selectRole();
	      Thread.sleep(3000);
	      
	        
	 
	  }
	  
	  
	  
	  
	  @Test    (priority = 4)
	    public void Autodesk_RemoveCustumRole() throws InterruptedException {
	    		    	 
	      
		  CustomRolePage remove = new CustomRolePage(driver);
	          
	      Thread.sleep(5000);	       
	      remove.removeRole();
	      
	        Thread.sleep(500);
	     	System.out.println(getTooltipValidation());			
			String actualText1 =  getTooltipValidation();
			Assert.assertEquals(actualText1, "Role has been removed successfully !");
	            
	      // Role has been removed successfully !
			 Thread.sleep(3000);	
	        driver.close();
	 
	  }
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
