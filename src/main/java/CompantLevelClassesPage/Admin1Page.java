package CompantLevelClassesPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Admin1Page {

	WebDriver driver;
	
	// constructer 
			public Admin1Page(WebDriver driver) {	
			this.driver = driver;	
		}
	
	
	By admin = By.xpath("//a[.=' Admin ']");
	
	public void gotoAdmin() {
		driver.findElement(admin).click();
	}
	
	
	By backadmin = By.xpath("//span[.='Admin']");
	
	public void BackToAdmin() {
		driver.findElement(backadmin).click();
	}
	
	
	
	
	
	// Warranty Setting
	// add warranty fiels
	
    By warrantysetting = By.xpath("//h3[.='Warranty Tickets Settings']");
	
	public void gotoWarrantyTicketSetting() {
		driver.findElement(warrantysetting).click();
	}
	
	
	 By createwarrantybtn = By.xpath("//button[@title='Add Custom Warranty Field']");
	 By enterwarrantycustomname = By.xpath("//input[@formcontrolname='displayTextName']");
	 By createwarrantysave = By.xpath("//button[.=' Save ']");
	
	 public void createWarrantyCustomField(String enteraddWarrantyCustomFiels) {
			driver.findElement(createwarrantybtn).click();		
			driver.findElement(enterwarrantycustomname).sendKeys(enteraddWarrantyCustomFiels);
			driver.findElement(createwarrantysave).click();
	 		
	}
	
	
	// edit warranty field
	
	By clickwarrantycustomfield = By.xpath("//div[.='automation - warranty custom field']");
	
	public void editWarrantyCustomField(String enterEditWarrantyCustomFiels) {
		driver.findElement(clickwarrantycustomfield).click();	
		driver.findElement(enterwarrantycustomname).clear();
		driver.findElement(enterwarrantycustomname).sendKeys(enterEditWarrantyCustomFiels);
		driver.findElement(createwarrantysave).click();
 		
}
	
	// delete warranty custom field
	
    By warrantycustomdelete = By.xpath("//button[.=' Delete ']");
    By warrantycustomyesdelete = By.xpath("//button[.='Yes, delete it!']");
	
	public void deleteWarrantyCustomField() {
		
		driver.findElement(warrantycustomdelete).click();	
		driver.findElement(warrantycustomyesdelete).click();
 		
}


	 
	 // Notification Setting
	 
	 
	 By notifictinsetting = By.xpath("//h3[.='Notification Settings']");
	 
	 public void gotoNotificationSetting() {
		 driver.findElement(notifictinsetting).click();
	 }
	 
	 
	 By addrulebtn = By.xpath("//span[.='Add Notification Rule']");
	 By enterday = By.id("days");
	 By saverule = By.xpath("//button[.='Save Rule']");
	 By clickok = By.xpath("//button[.='OK']");
	 
	 
	 public void createCloseoutNotificationRule() throws InterruptedException {
		 driver.findElement(addrulebtn).click();
		 driver.findElement(enterday).sendKeys("25");
		 driver.findElement(saverule).click();
		 Thread.sleep(2000);
		 driver.findElement(clickok).click();
		 
	 }
	 
	 
	 By expand = By.cssSelector(".p-dropdown-trigger");
	 By selectwarranty = By.xpath("//span[.='Warranty Item']");
	 
	 
	 public void createWarrantyNotificationRule() throws InterruptedException {
		 driver.findElement(addrulebtn).click();		 
		 driver.findElement(expand).click();
		 Thread.sleep(2000);
		 driver.findElement(selectwarranty).click();		 
		 driver.findElement(enterday).sendKeys("25");
		 driver.findElement(saverule).click();
		 Thread.sleep(2000);
		 driver.findElement(clickok).click();
		 
	 }
	 
	 
	 
	 
	 
	 
	  
	 
	By clickNotificationedit = By.xpath("//div[.='25 days before due date']/ancestor::div[contains(@class,'rule-item')][1]//button[@aria-label='Edit']");
	
	 
	 public void editCloseoutNotificationRule() throws InterruptedException {
		 
		 driver.findElement(clickNotificationedit).click();
		 driver.findElement(enterday).clear();
		 driver.findElement(enterday).sendKeys("35");		  
		 driver.findElement(saverule).click();
		 Thread.sleep(2000);
		 driver.findElement(clickok).click();
		 
	 }
	 
	  
	  
	
	  
	 By enabledisable = By.xpath("//div[.='35 days before due date']/ancestor::div[contains(@class,'rule-item')][1]//label[contains(@class,'switch')]");
	 
	
	 public void clickEnableDisable() {
		 driver.findElement(enabledisable).click();
	 }
	 
	 
	 By deletecloseoutNotification = By.xpath("//div[.='35 days before due date']/ancestor::div[contains(@class,'rule-item')][1]//button[@aria-label='Delete']");
	 By yesdeletecloseoutNotification = By.xpath("//button[.='Yes, Delete it!']");
	 By OkdeletecloseoutNotification = By.xpath("//button[.='OK']");
	 
	 public void deletecloseoutnotification() throws InterruptedException {
		 driver.findElement(deletecloseoutNotification).click();
		 driver.findElement(yesdeletecloseoutNotification).click();
		 Thread.sleep(3000);
		 driver.findElement(OkdeletecloseoutNotification).click();
		 
	 }

	 
	 
	 
	 
	
	
	
	
	
}
