package AutodeskClassesPage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AutodeskCloseoutSubTypePage {

	
	WebDriver driver;

	// constructer
	public AutodeskCloseoutSubTypePage(WebDriver driver) {
		this.driver = driver;
	}

	
	
	// closeout locaters add

	By closeout = By.id("menu5");
		
	public void clickCloseout() {	
	driver.findElement(closeout).click();		
	}
	
	
	By ommanual = By.id("menuc5");
	
	public void gotoOmManual() throws InterruptedException {	
		Thread.sleep(3000);
		driver.findElement(ommanual).click();	
		Thread.sleep(3000);
	}
	
 
	By addbtn = By.xpath("//span[.='Add']");
	
	By itemname = By.xpath("//input[@formcontrolname='closeoutItemName']");
	By specdropdown = By.id("onCustomDropdown");
	By specselect = By.xpath("(//p-dropdownitem[@class='p-element ng-star-inserted'])[1]");
	By Contractors = By.id("closeoutItemDropdown");
	By Company = By.xpath("//div[@title='HSM Contech']");   // for test envirement		
	
	public void enterNameWithSpec(String ItemName) throws InterruptedException {

		driver.findElement(addbtn).click();
		Thread.sleep(3000);
		driver.findElement(itemname).sendKeys(ItemName);
		driver.findElement(specdropdown).click();
		driver.findElement(specselect).click();
		driver.findElement(Contractors).click();
		driver.findElement(Company).click();		

	}
	
	
	By expandloaction = By.xpath("//span[.='Select location']");
	By enterlocation = By.xpath("//input[@placeholder='Search or add location']");
	By loactionaddbtn = By.xpath("//button[@class='location-add-btn']");
	By description1 = By.xpath("//textarea[@placeholder='Description']");
	By clciksubmit = By.xpath("(//button[.=' Submit '])[1]");
	
	
	public void enterLocationAndDescription(String Location, String Description) {
		
		driver.findElement(expandloaction).click();
		driver.findElement(enterlocation).sendKeys(Location);
		driver.findElement(loactionaddbtn).click();
		driver.findElement(description1).sendKeys(Description);
		driver.findElement(clciksubmit).click();
		
	}
	
	 // Approve Closeout
	
	By closeoutRows = By.xpath("//tr[@class='text-center ng-star-inserted']");                 // Return all rows (not individual buttons)

	public List<WebElement> getCloseoutList() {
	    return driver.findElements(closeoutRows);
	}
		
	
	By approveStatus = By.cssSelector(".chip.Approved");
	
	 public WebElement getApproveStatus() {
	        return driver.findElement(approveStatus);
	    }
	
	
	
	
	// Reject Closeout 
	 
	
	// reject 
	 
		 By reject = By.xpath("//span[@mattooltip='Reject']");
		 
		 public void clickReject() {
			 driver.findElement(reject).click();
		 }
		
	
		// assert reject
		 
		 By rejectStatus = By.cssSelector(".chip.Rejected");
			
		 public WebElement getRejectStatus() {
		        return driver.findElement(rejectStatus);
		    }
		
		
		
		
		// validate comments 
		 
		 By text = By.id("btn-input");
		 By send = By.xpath("//button[.=' Send ']");
		 
		 public void enterText(String enter) {
			 driver.findElement(text).sendKeys(enter);
			 driver.findElement(send).click();
		 }
		 
		 
	
	// Edit Closeout 
		 
		 By edit = By.xpath("//button[.='Edit']");
			By description = By.xpath("//textarea[@placeholder='Description']");
			By subt = By.xpath("//button[.=' Submit ']");
			
			 
			
			public WebElement clickEditBtn() {
			    return driver.findElement(edit);
			}
			
			public void enterItemAndDescription(String name, String Description) {
					 
				driver.findElement(itemname).clear();
				driver.findElement(itemname).sendKeys(name);
				driver.findElement(description).clear();
				driver.findElement(description).sendKeys(Description);
				driver.findElement(subt).click();		
				
			}
	
	
	
	
	
	// delete closeout 
			
			
			 // delete closeout item
			
			By deletebtn = By.xpath("//button[.='Delete']");
			By deleteyes = By.xpath("//button[.='Yes, delete it!']");
				
			
			public WebElement deleteBtn() {
				return driver.findElement(deletebtn);		 
			}
			
			public void deleteCloseout() {		 
				driver.findElement(deleteyes).click();
			}
			
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
