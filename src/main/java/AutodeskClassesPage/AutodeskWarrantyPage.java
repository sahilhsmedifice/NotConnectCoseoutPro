package AutodeskClassesPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AutodeskWarrantyPage {

	

	WebDriver driver;

	// constructer
	public AutodeskWarrantyPage(WebDriver driver) {		
		this.driver = driver;		
	}
	
	 
	By warranty = By.id("menu8");
	
	public void gotoWarranty() {
		driver.findElement(warranty).click();
	}
	
	
	By importwarranty = By.xpath("//span[.='IMPORT']");
	
	public void clickImport() {
		driver.findElement(importwarranty).click();
	}
	
	
	By importfile = By.cssSelector("ngx-dropzone input[type='file']");
	public void importCloseoutExcel() {
		driver.findElement(importfile).sendKeys("C:\\Testing Data\\BSW_THH_AI_Renovation_warranty_sample.xlsx");
	}
	
 
    By importbtn = By.xpath("//button[.=' Import Data ']");
	
	public void clickImportBtn() {
		driver.findElement(importbtn).click();
	}
	
	
	
	
	
	
	
	
}
