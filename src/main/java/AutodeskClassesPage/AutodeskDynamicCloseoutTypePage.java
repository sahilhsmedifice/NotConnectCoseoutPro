package AutodeskClassesPage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutodeskDynamicCloseoutTypePage {
	
	
	

	WebDriver driver;

	// constructer
	public AutodeskDynamicCloseoutTypePage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	 By setting = By.id("link9");
	 By projectsetting = By.xpath("//button[.='Project Settings']");
	 By closeoutsetting = By.xpath("//div[.=' Closeout Setting ']");
	 
	public void gotoCloseoutSetting() {
		driver.findElement(setting).click();
		driver.findElement(projectsetting).click();
		driver.findElement(closeoutsetting).click();
	}
	
	
	// add type
	
		By addtype = By.xpath("//button[.=' Add Type ']");
		By typename = By.xpath("//input[@formcontrolname='title']");
		By addbtn = By.xpath("//button[.=' Add ']");
		
		public void addCloseoutType(String TypeName) {
			driver.findElement(addtype).click();
			driver.findElement(typename).sendKeys(TypeName);
			driver.findElement(addbtn).click();
			 
		}
	
	
	// back to closeout 
		
		By closeout = By.id("link5");
		By dynamicType = By.id("menuc14");
	
	
//	public void gotoDynamicCloseoutType() throws InterruptedException {
////		driver.findElement(closeout).click();
////		Thread.sleep(3000);
////		driver.findElement(dynamicType).click();
//		
//		
//		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		    JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		    driver.findElement(closeout).click();
//
//		    // wait for the submenu item to exist in the DOM (replaces Thread.sleep)
//		    WebElement type = wait.until(ExpectedConditions.presenceOfElementLocated(dynamicType));
//
//		    // scroll the sidebar until the item is visible
//		    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", type);
//
//		    wait.until(ExpectedConditions.elementToBeClickable(dynamicType)).click();
//		
//		 
//	}
	
	
	
	By sidebarScroll = By.cssSelector("app-vertical-menu .ps");
	
	
	public void gotoDynamicCloseoutType() throws InterruptedException {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    driver.findElement(closeout).click();
	    Thread.sleep(5000);

	    // Locate sidebar scroll container
	    WebElement sidebar = wait.until(
	        ExpectedConditions.presenceOfElementLocated(sidebarScroll)
	    );

	    // Scroll down inside sidebar
	    new Actions(driver)
	        .scrollFromOrigin(
	            WheelInput.ScrollOrigin.fromElement(sidebar),
	            0, 500
	        ).perform();

	    // Wait and click Dynamic Closeout Type
	    Thread.sleep(3000);
	    wait.until(ExpectedConditions.elementToBeClickable(dynamicType)).click();
	    Thread.sleep(3000);
	}
	
	
	 
	
	
	
	
	
    By addbtn2 = By.xpath("//span[.='Add']");
	
	By itemname = By.xpath("//input[@formcontrolname='closeoutItemName']");
	By specdropdown = By.id("onCustomDropdown");
	By specselect = By.xpath("(//p-dropdownitem[@class='p-element ng-star-inserted'])[1]");
	By Contractors = By.id("closeoutItemDropdown");
	By Company = By.xpath("//div[@title='HSM Contech']");   // for test envirement		
	
	public void enterNameWithSpec(String ItemName) throws InterruptedException {

		driver.findElement(addbtn2).click();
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
				
	
	
	
	
	
	//////////////////
	
	
				// delete closeout type
				
	By deletetype = By.xpath("(//a[@title='Delete'])[1]");
	By yesdelettype = By.xpath("//button[.='Yes, delete it!']");
	
	
	public void deleteCloseoutType() throws InterruptedException {		 
		driver.findElement(deletetype).click();
		Thread.sleep(1000);
		driver.findElement(yesdelettype).click();
	}
	
	
	
	
	
	
	
	
	
	

}
