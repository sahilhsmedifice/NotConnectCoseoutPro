package CompanyLevelClassesTest;
 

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
import CompantLevelClassesPage.UserDirectoryPage;

 

public class UserDirectoryTest extends GlobalData {
	 
	
    @Test(priority = 1)
    public void CreateUser() throws InterruptedException {
        Initialize();
        LoginCredentials();
        Thread.sleep(5000);
        ProfileDropdown();
        
        
        UserDirectoryPage add = new UserDirectoryPage(driver);
	   	 
    	add.clickDirectary();  
        Thread.sleep(3000);
         ProfileDropdown();         // use for close dropdown
         Thread.sleep(8000);     
         add.addUser("User-Test", "sahilchouhan818@gmail.com", "QA-1");
        
         
    }
    
    
     
    
    
  @Test     (priority = 2)
  public void SearchUser() throws InterruptedException {
  	
  	UserDirectoryPage search = new UserDirectoryPage(driver);

      Thread.sleep(8000);                
      search.enterUserName("sahilchouhan818@gmail.com");     
      Thread.sleep(3000);    
    
    WebElement username = driver.findElement(By.xpath("//td[@class='email-cell']"));   
      System.out.println(username.getText().trim());
      String actualText = username.getText().trim();	   
	   Assert.assertEquals(actualText, "sahilchouhan818@gmail.com"); 
       
	   driver.navigate().refresh();
	   Thread.sleep(8000); 
	   
	   
  }
    
    
    
    
  @Test     (priority = 3)
  public void TotalUserCount() throws InterruptedException {
  	
  	UserDirectoryPage count = new UserDirectoryPage(driver);

      Thread.sleep(3000);                
 
    List<WebElement> users = count.getUsersList();   
    int actualUsersCount = users.size(); 
    WebElement totalUsersCount = driver.findElement(By.xpath("(//div[@class='stat-value'])[1]"));
    int expectedUsersCount = Integer.parseInt(
        totalUsersCount.getText().trim()
    );

    Assert.assertEquals(actualUsersCount, expectedUsersCount,"Total users count is not matching");
    System.out.println("Total Users Count: " + actualUsersCount);

	   
  }
    
    
  
  
  @Test     (priority = 4)
  public void AdminMemberFilter() throws InterruptedException {
  	
  	UserDirectoryPage count = new UserDirectoryPage(driver);

      Thread.sleep(5000);                
 
    count.OpenFilter();   
    count.ApplyAdminFilter();
           
    String expectedRole = "Admin";
    List<WebElement> allMemberRoles = count.getMemberRoles();
    int expectedAdminCount = 0;

    for (WebElement role : allMemberRoles) {
        if (role.getText().trim().equals(expectedRole)) {
            expectedAdminCount++;
        }
    }

    System.out.println("Total Admin Members Before Filter: " + expectedAdminCount);
    Thread.sleep(3000);

    List<WebElement> filteredRoles = count.getMemberRoles();
    int actualAdminCount = filteredRoles.size();
    System.out.println("Total Members After Admin Filter: " + actualAdminCount);
    
    Assert.assertEquals(actualAdminCount, expectedAdminCount,"Admin filter count is not matching.");

    for (WebElement role : filteredRoles) {
        String actualRole = role.getText().trim();
        Assert.assertEquals(actualRole, expectedRole,"Incorrect role displayed after Admin filter: " + actualRole);
    }

    System.out.println("Admin filter validation completed successfully.");
    
    
    Thread.sleep(2000);
    driver.navigate().refresh();
    Thread.sleep(8000);
    
     
  } 
    
    


  @Test     (priority = 5)
  public void ManagerMemberFilter() throws InterruptedException {
  	
  	UserDirectoryPage count = new UserDirectoryPage(driver);

      Thread.sleep(5000);                
 
    count.OpenFilter();   
    count.ApplyManagerFilter();
           
    String expectedRole = "Manager";
    List<WebElement> allMemberRoles = count.getMemberRoles();
    int expectedManagerCount = 0;

    for (WebElement role : allMemberRoles) {
        if (role.getText().trim().equals(expectedRole)) {
        	expectedManagerCount++;
        }
    }

    System.out.println("Total Manager Members Before Filter: " + expectedManagerCount);
    Thread.sleep(3000);

    List<WebElement> filteredRoles = count.getMemberRoles();
    int actualManagerCount = filteredRoles.size();
    System.out.println("Total Members After Manager Filter: " + actualManagerCount);
    
    Assert.assertEquals(actualManagerCount, expectedManagerCount,"Manager filter count is not matching.");

    for (WebElement role : filteredRoles) {
        String actualRole = role.getText().trim();
        Assert.assertEquals(actualRole, expectedRole,"Incorrect role displayed after Manager filter: " + actualRole);
    }

    System.out.println("Manager filter validation completed successfully.");
     
    Thread.sleep(2000);
    driver.navigate().refresh();
    Thread.sleep(8000);    
    
  } 
  
  
  

  @Test     (priority = 6)
  public void WarrantyAdminMemberFilter() throws InterruptedException {
  	
  	UserDirectoryPage count = new UserDirectoryPage(driver);

      Thread.sleep(5000);                
 
    count.OpenFilter();   
    count.ApplyWarrantyAdminFilter();
           
    String expectedRole = "Warranty Admin";
    List<WebElement> allMemberRoles = count.getMemberRoles();
    int expecteWAdminCount = 0;

    for (WebElement role : allMemberRoles) {
        if (role.getText().trim().equals(expectedRole)) {
        	expecteWAdminCount++;
        }
    }

    System.out.println("Total Warranty Admin Members Before Filter: " + expecteWAdminCount);
    Thread.sleep(3000);

    List<WebElement> filteredRoles = count.getMemberRoles();
    int actualWAdminCount = filteredRoles.size();
    System.out.println("Total Members After Warranty Admin Filter: " + actualWAdminCount);
    
    Assert.assertEquals(actualWAdminCount, expecteWAdminCount,"Warranty Admin filter count is not matching.");

    for (WebElement role : filteredRoles) {
        String actualRole = role.getText().trim();
        Assert.assertEquals(actualRole, expectedRole,"Incorrect role displayed after Warranty Admin filter: " + actualRole);
    }

    System.out.println("Warranty Admin filter validation completed successfully.");
     
    Thread.sleep(2000);
    driver.navigate().refresh();
    Thread.sleep(8000);    
    
  } 
  
   
  
  

  @Test     (priority = 7)
  public void UserMemberFilter() throws InterruptedException {
  	
  	UserDirectoryPage count = new UserDirectoryPage(driver);

      Thread.sleep(5000);                
 
    count.OpenFilter();   
    count.ApplyUserFilter();
           
    String expectedRole = "User";
    List<WebElement> allMemberRoles = count.getMemberRoles();
    int expecteUserCount = 0;

    for (WebElement role : allMemberRoles) {
        if (role.getText().trim().equals(expectedRole)) {
        	expecteUserCount++;
        }
    }

    System.out.println("Total User Members Before Filter: " + expecteUserCount);
    Thread.sleep(3000);

    List<WebElement> filteredRoles = count.getMemberRoles();
    int actualUserCount = filteredRoles.size();
    System.out.println("Total Members After User Filter: " + actualUserCount);
    
    Assert.assertEquals(actualUserCount, expecteUserCount,"User filter count is not matching.");

    for (WebElement role : filteredRoles) {
        String actualRole = role.getText().trim();
        Assert.assertEquals(actualRole, expectedRole,"Incorrect role displayed after User filter: " + actualRole);
    }

    System.out.println("User filter validation completed successfully.");
     
    Thread.sleep(2000);
    driver.navigate().refresh();
    Thread.sleep(8000);    
    
  } 
  
  
  
  


  @Test     (priority = 8)
  public void ReadOnlyMemberFilter() throws InterruptedException {
  	
  	UserDirectoryPage count = new UserDirectoryPage(driver);

      Thread.sleep(5000);                
 
    count.OpenFilter();   
    count.ApplyReadOnlyFilter();
           
    String expectedRole = "Read-Only";
    List<WebElement> allMemberRoles = count.getMemberRoles();
    int expecteReadOnlyCount = 0;

    for (WebElement role : allMemberRoles) {
        if (role.getText().trim().equals(expectedRole)) {
        	expecteReadOnlyCount++;
        }
    }

    System.out.println("Total Read Only Members Before Filter: " + expecteReadOnlyCount);
    Thread.sleep(3000);

    List<WebElement> filteredRoles = count.getMemberRoles();
    int actualReadOnlyCount = filteredRoles.size();
    System.out.println("Total Members After Read Only Filter: " + actualReadOnlyCount);
    
    Assert.assertEquals(actualReadOnlyCount, expecteReadOnlyCount,"Read Only filter count is not matching.");

    for (WebElement role : filteredRoles) {
        String actualRole = role.getText().trim();
        Assert.assertEquals(actualRole, expectedRole,"Incorrect role displayed after Read Only filter: " + actualRole);
    }

    System.out.println("User filter validation completed successfully.");
     
    Thread.sleep(2000);
    driver.navigate().refresh();
    Thread.sleep(8000);    
    
  } 
  
  
  
  
   
  @Test     (priority = 9)
  public void InviteUser_UsersListTab() throws InterruptedException {
  	
  	UserDirectoryPage resend = new UserDirectoryPage(driver);

      Thread.sleep(8000);                
      resend.enterUserName("sahilchouhan818@gmail.com");     
      Thread.sleep(3000);       
    
      resend.ResendInvite1();
      
      Thread.sleep(500); 
      System.out.println(getTooltipValidation());
      String actualText =  getTooltipValidation();
	  Assert.assertEquals(actualText, "Invite sent successfully");
	  
	 
  }
  
  
  
  @Test     (priority = 10)
  public void InviteUser_ViewDetailPanel() throws InterruptedException {
  	
  	UserDirectoryPage reinvite = new UserDirectoryPage(driver);

      Thread.sleep(5000);                
      
      reinvite.ResendInvite2();

      Thread.sleep(500); 
      System.out.println(getTooltipValidation());
      String actualText =  getTooltipValidation();
	  Assert.assertEquals(actualText, "Invite sent successfully");

	   
  }
  
  
  @Test     (priority = 11)
  public void UserStatus_Invited() throws InterruptedException {
  	
  	UserDirectoryPage resendinvite = new UserDirectoryPage(driver);

      Thread.sleep(5000);       
           
      System.out.println(resendinvite.UserStatus());
      String actualText =  resendinvite.UserStatus();
	  Assert.assertEquals(actualText, "Invited");
      
	  Thread.sleep(2000);           
	  driver.navigate().refresh();
	  Thread.sleep(5000); 
	   
  }
  
   
    

    
    @Test     (priority = 12)
    public void editUser() throws InterruptedException {
    	
    	UserDirectoryPage edit = new UserDirectoryPage(driver);
  
        Thread.sleep(5000);    
        
        String desiredUserName = "User-Test";
        List<WebElement> users = edit.getUsersList();

        for (WebElement u : users) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", u);
            Thread.sleep(100);   
         
            if (u.getText().contains(desiredUserName)) {
            	 System.out.println("User found: " + desiredUserName);
                WebElement editButton = u.findElement(By.xpath("./td[6]/div/button[2]"));
                                
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", editButton);
                break;  
            }            
        }
        
     
        edit.enterEditDetails("User-Test Updated", "QA-2");
              
    }
 
    
    
    
    
    
    
    @Test    (priority = 13)
    public void deleteUser() throws InterruptedException {
    	UserDirectoryPage delete = new UserDirectoryPage(driver);
     
        Thread.sleep(4000);
        
        
        
        String desiredUserName = "User-Test Updated";
        List<WebElement> users = delete.getUsersList();

        for (WebElement u : users) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", u);
            Thread.sleep(100);   
         
            if (u.getText().contains(desiredUserName)) {
                WebElement editButton = u.findElement(By.xpath("./td[6]/div/button[3]"));
                                
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", editButton);
                break;  
            }            
        }
        delete.deleteUser();
              
        Thread.sleep(3000);
        
        driver.close();
        
    }
    
    
    
    
    

}
