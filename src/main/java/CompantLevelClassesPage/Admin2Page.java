package CompantLevelClassesPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Admin2Page {

	
    WebDriver driver;
	
	// constructer 
    
		public Admin2Page(WebDriver driver) {	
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
			
		
			
			// Assets Setting
			// add assets fields
			
		    By assetsetting = By.xpath("//h3[.='Assets Settings']");
			
			public void gotoAssetTicketSetting() {
				driver.findElement(assetsetting).click();
			}
	
	
	 
	        By addassetcustonfield = By.xpath("//span[.=' Add Custom Asset Field']");
	        By enterassetfieldname = By.xpath("//input[@formcontrolname='displayTextName']");
	        By savebtn = By.xpath("//button[.=' Save ']");
	        
	        
	        public void CreateAssetCustomField(String AssetFieldName) {
				driver.findElement(addassetcustonfield).click();
				driver.findElement(enterassetfieldname).sendKeys(AssetFieldName);
				driver.findElement(savebtn).click();				
				
			}
	        
	
	        public void EditAssetCustomField(String AssetFieldNameEdit) {
				 
				driver.findElement(enterassetfieldname).sendKeys(AssetFieldNameEdit);
				driver.findElement(savebtn).click();				
				
			}
	
	        
			 	    
	        By assetcustomdelete = By.xpath("//button[.=' Delete ']");
	        By yesassetcustomdelete = By.xpath("//button[.='Yes, delete it!']");
  
	        public void deleteAssetCustomField() {
				 				 
				driver.findElement(assetcustomdelete).click();	
				driver.findElement(yesassetcustomdelete).click();				
				
			}
	        
	        

//  Checklist Templates
	        
	        By checklisttemplate = By.xpath("//h3[.='Checklist Templates']");
	        
	        public void gotochecklisttemplate() {				 				 
				driver.findElement(checklisttemplate).click();					  
	        }
	        
	        
	        By checklistcreatebtn = By.xpath("//button[.='Create Template']");
	        By enterchecklistname = By.xpath("//input[@formcontrolname='name']");	        
	        By enterTaskName = By.xpath("//input[@placeholder='Enter Task name...']");	        
	        By addbtn = By.xpath("//button[.='+ Add']");
	        By createtemplate = By.xpath("//button[@class='btn-save-template']");
	        
	        public void createChecklisttemplate(String ChecklistName, String TaskName ) {			
	        	
				driver.findElement(checklistcreatebtn).click();							
				driver.findElement(enterchecklistname).sendKeys(ChecklistName);
				driver.findElement(enterTaskName).sendKeys(TaskName);				
				driver.findElement(addbtn).click();				
				driver.findElement(createtemplate).click();
				
	        }
	        
	        
	        
	        
	       By editbtn = By.xpath("//span[normalize-space()='Automation Checklist Template']/ancestor::tr//button[@title='Edit']");
	       
	        
	       public void editChecklisttemplate(String ChecklistNameedit, String TaskNameedit) {			
	        	
				driver.findElement(editbtn).click();		
				driver.findElement(enterchecklistname).clear();
				driver.findElement(enterchecklistname).sendKeys(ChecklistNameedit);
				driver.findElement(enterTaskName).clear();
				driver.findElement(enterTaskName).sendKeys(TaskNameedit);				
				driver.findElement(addbtn).click();				
				driver.findElement(createtemplate).click();
				
	        }
	        
	         
	        
	       By delete = By.xpath("//span[normalize-space()='Automation Checklist Template Updated']/ancestor::tr//button[@title='Delete']");
	       By yesdelete = By.xpath("//button[.='Yes, delete it']");
	       
	       public void deleteChecklistTemplate() {
				 
				driver.findElement(delete).click();	
				driver.findElement(yesdelete).click();				
				
			}
	        
	        
	       
	       
	        
	
	
	
	
	
	
}




