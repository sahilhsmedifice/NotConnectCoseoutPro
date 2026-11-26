package AutodeskClassesPage;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AutodeskCloseoutItemPage {


	WebDriver driver;

	// constructer
	public AutodeskCloseoutItemPage(WebDriver driver) {		
		this.driver = driver;		
	}
	
	 
	
	
	By closeout = By.id("menu5");
	public void gotoCloseoutTab() {
		driver.findElement(closeout).click();
	//	driver.findElement(expand).click();
	}
	
	By expand = By.cssSelector(".pi.pi-angle-down");
	By reimport = By.xpath("(//a[@target='undefined'])[2]");
	
	public void openImportModal() {
		driver.findElement(expand).click();
//		driver.findElement(expand).click();
		driver.findElement(reimport).click();
	}
	
	By importfile = By.cssSelector("ngx-dropzone input[type='file']");
//	By importfile2 = By.cssSelector(".import-dropzone input[type='file']");
	
	public void importCloseoutExcel() {
		driver.findElement(importfile).sendKeys("C:\\Testing Data\\closeout_sample -  BSW_THH_AI_Renovation.xlsx");
	}
	
	 
	
	 By uploadfile = By.xpath("//button[.=' Import Data ']");
	 
	 public void clickUploadFile() {
			driver.findElement(uploadfile).click();
			 
		}
	
	
	
	 

	By expandtype = By.xpath("(//span[.='Select type'])[1]");
	By selectom = By.xpath("//div[.=' O & M Manuals ']");
	 
	 public void selectOmManual() {
			driver.findElement(expandtype).click();		 
			driver.findElement(selectom).click();	
		}
	
	 
	 By selectas = By.xpath("//div[.=' As-Builts ']");
	 
	 public void selectAsBuild() {
			driver.findElement(expandtype).click();		 
			driver.findElement(selectas).click();	
		}
	
	 
	 
	 By update = By.xpath("//button[.=' Update ']");
	 public void uploadCloseout() {
			driver.findElement(update).click();		 			 
		}
	 
	 
	  
	 
	 
	 
	 
	 //////////////////////
	 
	 
	 
	 
	// closeout locaters add

		By closeoutA = By.id("menu5");
			
		public void clickCloseout() {	
		driver.findElement(closeoutA).click();
			
		}
		
		

		By addBtn = By.cssSelector(".px-3.py-2.d-flex.align-items-center.export-area");
		By itemname = By.xpath("//input[@formcontrolname='closeoutItemName']");
		By specdropdown = By.id("onCustomDropdown");
		By specselect = By.xpath("(//p-dropdownitem[@class='p-element ng-star-inserted'])[1]");
		By Contractors = By.id("closeoutItemDropdown");
	 //   By Company = By.xpath("//div[.=' HSM Contech ']");
		By Company = By.xpath("//div[@title='HSM Contech']");   // for test envirement
		
		
		public void enterNameWithSpec(String ItemName) {

			driver.findElement(addBtn).click();
			driver.findElement(itemname).sendKeys(ItemName);
			driver.findElement(specdropdown).click();
			driver.findElement(specselect).click();
			driver.findElement(Contractors).click();
			driver.findElement(Company).click();
			

		}

		// locaters

	  	By closeoutType = By.id("typesCloseoutItemDropdown");
	  	By warranties = By.xpath("(//li[@class='p-ripple p-element p-dropdown-item'])[1]");
		By calender = By.cssSelector(".fa.fa-calendar");
		By selectDate = By.xpath("//span[normalize-space()='20']");
		By Subt = By.xpath("//button[.=' Submit ']");

		// method

		public void submitTypeAndDate() {
			
			driver.findElement(closeoutType).click();
			driver.findElement(warranties).click();	
			
			driver.findElement(calender).click();
			driver.findElement(selectDate).click();
			driver.findElement(Subt).click();

		}
		
		  
		 
		
		// update closeout status locaters
		
		//  approve  assert
		
		By approveStatus = By.cssSelector(".chip.Approved");
		
		 public WebElement getApproveStatus() {
		        return driver.findElement(approveStatus);
		    }
		
			
		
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
		 
		 // assert comment 
		 
		 
 
		  
		
		
		// Update Closeout
		
		 
		By closeoutRows = By.xpath("//tr[@class='text-center ng-star-inserted']");                 // Return all rows (not individual buttons)

		public List<WebElement> getCloseoutList() {
		    return driver.findElements(closeoutRows);
		}
		
		
		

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
		
		
		
		 // delete closeout item
		
		By deletebtn = By.xpath("//button[.='Delete']");
		By deleteyes = By.xpath("//button[.='Yes, delete it!']");
			
		
		public WebElement deleteBtn() {
			return driver.findElement(deletebtn);		 
		}
		
		public void deleteCloseout() {		 
			driver.findElement(deleteyes).click();
		}
		
		 
		 
		
		
		
		 //     restore closeout item
		
		
		By archivepage = By.xpath("//a[.='Archived Items']");	
		By restoreclick = By.xpath("//a[@title='Restore']");
		
		
		
		public void archiveCloseout() {
			driver.findElement(archivepage).click();
			driver.findElement(restoreclick).click();
		}
		
		
		
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	
	
}
