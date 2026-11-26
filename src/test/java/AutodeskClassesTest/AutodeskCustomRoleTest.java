package AutodeskClassesTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import AutodeskClassesPage.AutodeskCustomRolePage;
import CompantLevelClassesPage.GlobalData;

public class AutodeskCustomRoleTest extends GlobalData {

	
	  @Test    (priority = 1)
	    public void Autodesk_CreateCustomRole() throws InterruptedException {
	    		    	 
	         Initialize();
	         LoginCredentials();
	         selectAutodeskProject();	        
	
	
	         AutodeskCustomRolePage addrole = new AutodeskCustomRolePage(driver);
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
	    		    	 
	      
	         AutodeskCustomRolePage duplicaterole = new AutodeskCustomRolePage(driver);
	          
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
	    		    	 
	      
	         AutodeskCustomRolePage roles = new AutodeskCustomRolePage(driver);
	          
	      Thread.sleep(3000);
	      roles.OpenRoleList();
	      Thread.sleep(3000);
	      
	      roles.selectRole();
	      Thread.sleep(3000);
	      
	        
	 
	  }
	  
	  
	  
	  
	  @Test    (priority = 4)
	    public void Autodesk_RemoveCustumRole() throws InterruptedException {
	    		    	 
	      
	         AutodeskCustomRolePage remove = new AutodeskCustomRolePage(driver);
	          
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
