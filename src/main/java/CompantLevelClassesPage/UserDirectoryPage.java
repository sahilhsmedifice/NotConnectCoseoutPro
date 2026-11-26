package CompantLevelClassesPage;

  
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class UserDirectoryPage {

    WebDriver driver;

    // Constructor
    public UserDirectoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators      Create User
    By directary = By.xpath("//a[@routerlink='/userdirectory']");
    By addBtn = By.xpath("//button[.=' Add User ']");
    By Name = By.xpath("//input[@placeholder='Enter full name']");
    By Mail = By.xpath("//input[@formcontrolname='email']");
    By Title = By.xpath("//input[@formcontrolname='designation']");
    By dropdown = By.xpath("//select[@formcontrolname='roleId']");
    By submit = By.xpath("//button[.=' Add ']");
    
    
    // Actions
    public void clickDirectary() {
        driver.findElement(directary).click();
    }

    public void addUser(String name, String mail, String title) throws InterruptedException {
        driver.findElement(addBtn).click();
        Thread.sleep(3000);
        driver.findElement(Name).sendKeys(name);
        driver.findElement(Mail).sendKeys(mail);
        driver.findElement(Title).sendKeys(title);        
        
        Select select = new Select(driver.findElement(dropdown));
        select.selectByValue("2");
             
        driver.findElement(submit).click(); // Enable if needed
        
    }
    
    
    
    
    
    // parent locater
    By userList = By.xpath("//tr[@class='user-row ng-star-inserted']");
    
 // Get all user rows      Parent
    public List<WebElement> getUsersList() {
        return driver.findElements(userList);
    }
         
    
    // search user 
    
    
    By searchfiels = By.xpath("//input[@placeholder='Search User']");
    
    public void enterUserName(String searchusername) {
    	driver.findElement(searchfiels).sendKeys(searchusername);
    }
    
    
    
    // Filter 
    
    
    public List<WebElement> getMemberRoles() {
        return driver.findElements(
            By.xpath("//tr[@class='user-row ng-star-inserted']/td[2]")
        );
    }
    
    
    
  By openfilter  = By.xpath("//button[.=' Filter ']");
    
    public void OpenFilter() {
    	driver.findElement(openfilter).click();
    }
        
    
    By clickadmin  = By.xpath("//label[.='Admin']");  
    By clickapply  = By.xpath("//button[.=' Apply Filter ']");
    
    public void ApplyAdminFilter() throws InterruptedException {
    	driver.findElement(clickadmin).click();
    	driver.findElement(clickapply).click();
    	Thread.sleep(5000);
    }
    
    
    By clickmanager  = By.xpath("//label[.='Manager']"); 
    public void ApplyManagerFilter() throws InterruptedException {
    	driver.findElement(clickmanager).click();   
    	driver.findElement(clickapply).click();
    	Thread.sleep(5000);
    }
    
    
    By clickwarrantyadmin = By.xpath("//label[.='Warranty Admin']"); 
    public void ApplyWarrantyAdminFilter() throws InterruptedException {
    	driver.findElement(clickwarrantyadmin).click();   
    	driver.findElement(clickapply).click();
    	Thread.sleep(5000);
    }
    
    
    
    By clickuser = By.xpath("//label[.='User']"); 
    public void ApplyUserFilter() throws InterruptedException {
    	driver.findElement(clickuser).click();   
    	driver.findElement(clickapply).click();
    	Thread.sleep(5000);
    }
    
    
    By clickreadonly = By.xpath("//label[.='Read-Only']"); 
    public void ApplyReadOnlyFilter() throws InterruptedException {
    	driver.findElement(clickreadonly).click();   
    	driver.findElement(clickapply).click();
    	Thread.sleep(5000);
    }
    
    
    
    
    
    
    
    // Reinvite User - user list
    
   By reinvitebtn = By.xpath("//button[.=' Re-Invite ']");
   By yesresend = By.xpath("//button[.='Yes, resend']");
   
   
   public void ResendInvite1() throws InterruptedException {
       driver.findElement(reinvitebtn).click();
       Thread.sleep(2000);
       driver.findElement(yesresend).click();
   }
    
    
    
   // Reinvite User - view user detail
    
    By viewbtn = By.xpath("//button[@title='View']");
    By resendinvite = By.xpath("//button[.=' Resend Invite ']");
    
    public void ResendInvite2() throws InterruptedException {
        driver.findElement(viewbtn).click();
        Thread.sleep(2000);
        driver.findElement(resendinvite).click();
        Thread.sleep(2000);
        driver.findElement(yesresend).click();
        
    }
    
    
    
    
    By userststus = By.xpath("//span[@class='badge-status badge-inactive']");
    
    public String UserStatus() {
    	return driver.findElement(userststus).getText();
    }
    
    
     
    
    
    
  // Edit User
      
    By editSubmit = By.xpath("//button[@class='btn-submit']");
            
  // Edit Action
    
    public void enterEditDetails(String name, String title) {
    	driver.findElement(Name).clear();
    	driver.findElement(Name).sendKeys(name);
    	driver.findElement(Title).clear();
    	driver.findElement(Title).sendKeys(title);
    	driver.findElement(editSubmit).click();
    	
    	
    }
    
    
    // Delete User
    
    By deleteYes = By.xpath("//button[.='Yes']");
    
    public void deleteUser() {
    	driver.findElement(deleteYes).click();
    }
    
    
    
    
}