package AutodeskClassesPage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutodeskCustomRolePage {

	
	WebDriver driver;
	
	  // Constructor
  public AutodeskCustomRolePage(WebDriver driver) {
      this.driver = driver;        
  }
	
	
	
	// goto Roles and Permission Tab
  
  By clicksetting = By.id("menu9");
  By clickuserpermission = By.xpath("//span[.='User Permissions']");
  
 
  public void gotoUserPermissionTab() throws InterruptedException {
	  Thread.sleep(2000);
	  driver.findElement(clicksetting).click();
	  Thread.sleep(2000);
	  driver.findElement(clickuserpermission).click();
	  
  }
  
  
  By clickmanagerole = By.xpath("//button[.=' Manage Role ']");
  By enterrolename = By.id("PhaseName");
  By clickaddrole = By.xpath("//button[.=' Add Role ']");
  By clickyes = By.xpath("//button[.='Yes']");
   
  
	public void createRole(String RoleName) {
		
		  driver.findElement(clickmanagerole).click();
		  driver.findElement(enterrolename).sendKeys(RoleName);
		  driver.findElement(clickaddrole).click();
		  driver.findElement(clickyes).click();
		  
	}
	 
	

	
	
   public void createDuplicateRole(String RoleName) {
		
	      driver.findElement(enterrolename).clear();
		  driver.findElement(enterrolename).sendKeys(RoleName);
		  driver.findElement(clickaddrole).click();
		  driver.findElement(clickyes).click();
		  
	}
   
   
   
   
   // verify user in dropdown
   
   By expandroles = By.xpath("//div[@role='button']");
   
   public void OpenRoleList() {			       
		  driver.findElement(expandroles).click();		  
	}
   
   
   
   
   
   By RoleList = By.xpath("//p-dropdownitem[@class='p-element ng-star-inserted']");
   
   
   public List<WebElement> getRoleList() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(RoleList));
	    return driver.findElements(RoleList);
	}
   
   
   
   
   public void selectRole() throws InterruptedException{
		
		Thread.sleep(10000);
	String desiredRoleName = "TestRoleAutomation";
	List<WebElement> Roles = getRoleList();

	for (int i = 0; i < Roles.size(); i++) {
		WebElement Role = Roles.get(i);
		String UserName = Role.getText();

		if (UserName.contains(desiredRoleName)) {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", Role);
			Thread.sleep(500);
			Role.click();
			break;
		}
	}
	 
	
   }
	
	
   
   
   // Remove Role 
   
   
   
   
 By removebtn = By.xpath("//button[.=' Remove Role ']");
 By clickyesdelete = By.xpath("//button[.='Yes']");
   
   public void removeRole() throws InterruptedException {			       
		  driver.findElement(clickmanagerole).click();	
		  Thread.sleep(3000);	
		  driver.findElement(removebtn).click();
		  driver.findElement(clickyesdelete).click();
	}
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
	
}
