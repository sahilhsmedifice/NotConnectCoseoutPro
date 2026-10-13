package AutodeskClassesPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AutodeskCloseoutItemPage {


	WebDriver driver;

	// constructer
	public AutodeskCloseoutItemPage(WebDriver driver) {		
		this.driver = driver;		
	}
	
	 
//
//	driver.findElement(By.id("menu5")).click();
//	
//	driver.findElement(By.cssSelector(".pi.pi-angle-down")).click();
//	
//	driver.findElement(By.xpath("(//a[@target='undefined'])[2]")).click();
//	
//	driver.findElement(By.cssSelector("ngx-dropzone input[type='file']"))
//      .sendKeys("C:\\File Types\\xlsx sample file.xlsx");
//	
	
	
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
		driver.findElement(importfile).sendKeys("C:\\Testing Data\\BSW_THH_AI_Renovation_closeout_sample.xlsx");
	}
	
	public void importCloseoutExcel2() {
		driver.findElement(importfile).sendKeys("C:\\Testing Data\\NotConnect_Automation_Project_closeout_sample1.xlsx");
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
	 
	 
	  
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	
	
}
