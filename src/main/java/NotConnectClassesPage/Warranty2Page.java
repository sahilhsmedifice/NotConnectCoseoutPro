package NotConnectClassesPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Warranty2Page {

	WebDriver driver;
	
	  // Constructor
    public Warranty2Page(WebDriver driver) {
        this.driver = driver;        
    }
    
	
	
	By nextbtn = By.xpath("//button[.=' Next ']");
	
	public void clickNextBtn() throws InterruptedException {
		 
		driver.findElement(nextbtn).click();
		Thread.sleep(3000);
	}
			
    
   By expandcomptrade = By.xpath("//span[.=' Select Company or Trade ']");
   By expandcompany = By.xpath("//span[@title='Company']");
   By selecthsm = By.xpath("//span[@title='HSM Contech']");
   
   By expandname = By.xpath("//span[.='Select Name']");
   By selectsahil = By.xpath("//li[.='Sahil Chauhan']");
    
   By duedate = By.xpath("//input[@id='dueDate']");
   By clicknext = By.cssSelector(".next");
   By selectdate2 = By.xpath("(//span[.='2'])[1]");
   
   
    
  public void crreateWorkflow() throws InterruptedException {
	  
		Thread.sleep(2000);
		driver.findElement(expandcomptrade).click();
		Thread.sleep(1000);
		driver.findElement(expandcompany).click();
		Thread.sleep(1000);
		driver.findElement(selecthsm).click();
		Thread.sleep(1000);
		driver.findElement(expandname).click();
		Thread.sleep(1000);
		driver.findElement(selectsahil).click();
		Thread.sleep(1000);
		driver.findElement(duedate).click();
		Thread.sleep(1000);
		driver.findElement(clicknext).click();
		Thread.sleep(1000);
		driver.findElement(selectdate2).click();		
		
	}
	


  // open tab 
  
  
  By opentab = By.xpath("//label[.='Open']");
  
  public void gotoOpenTab() throws InterruptedException {	  
	  Thread.sleep(3000);
	  driver.findElement(opentab).click();	 
	  Thread.sleep(3000);
  }
  
  
  
  By warrantyname = By.xpath("//div[.=' automation warranty 2 ']");

	public String getWarrantyName() {
	    return driver.findElement(warrantyname).getText();
	}
  
	public void clickWarranty() throws InterruptedException {	  
		  Thread.sleep(2000);
		  driver.findElement(warrantyname).click();	 
		  Thread.sleep(2000);
	  }
  
  // verify status
	 
	  By warrantystatus = By.xpath("//div[@id='warrantyDetailsStatus']");

		public String getWarrantyStatus() {
		    return driver.findElement(warrantystatus).getText();
		}
  
  
  // upload workflow
		
		By uploadbtnworkflow = By.xpath("//i[@class='fa fa-upload text-primary']");		
		By workflowdescription = By.xpath("//textarea[@formcontrolname='description']");		
        By opencalenderworkflow = By.xpath("//input[@formcontrolname='returnDate']");     
        By clicknextworkflow = By.xpath("//span[text()='›']");    
        By selectdate2workflow = By.xpath("(//span[.='2'])[1]");
  
  
	public void uploadWarrantyWorkflow(String DespcriotionWorkflow) throws InterruptedException {
		
		  driver.findElement(uploadbtnworkflow).click();
		  Thread.sleep(3000);
		  driver.findElement(workflowdescription).sendKeys(DespcriotionWorkflow);
		  driver.findElement(opencalenderworkflow).click();	
		  Thread.sleep(1000);
		  driver.findElement(clicknextworkflow).click();
		  Thread.sleep(1000);
		  driver.findElement(selectdate2workflow).click();	
		  
		
	}
	
	
	
	By submitbtnworkflow = By.xpath("//button[.=' Submit Documents ']");
	
	public void clickSubmitWorkflow() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(submitbtnworkflow).click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
