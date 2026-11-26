package NotConnectClassesPage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WarrantyPage {

    WebDriver driver;
    WebDriverWait wait;

    
    
    
    
    // Constructor
    public WarrantyPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    
    
    // Navigate warranty and select warranty duration 
    

    // ====== LOCATORS ======
    public By Warrantticket = By.id("link8");
        
    By warrantyduration = By.xpath("//span[.='Select Warranty Duration']");
    By selectduration = By.xpath("//div[.=' 2 Year ']");
    By submit = By.xpath("(//button[.=' Update '])[2]");
     
    public void slelectWarrantyDuration() throws InterruptedException {
    	 driver.findElement(warrantyduration).click();
    	 driver.findElement(selectduration).click();
    	 Thread.sleep(1000);
    	 driver.findElement(submit).click();
    }
    
    
    
    
    
    // warranty Template
    
    By expndworkflow = By.xpath("//div[@title='Export Log/Workflow Template']");
    By workflowtemplate = By.xpath("//span[.='Workflow Template']");
    
    public void gotoWorkflowTemplate() {
    	driver.findElement(expndworkflow).click();
    	driver.findElement(workflowtemplate).click();

    }
    
    
    By addtemplate = By.xpath("//span[.='Add Template']");
    By tempname = By.id("tempname");
    By expandcomptemp = By.xpath("(//span[.=' Select Company or Trade '])[1]");
    By expandcompanies = By.xpath("//span[@title='Companies']");
    By selecthsm = By.xpath("//span[@title='HSM Contech']");   
    By expandname = By.xpath("(//span[.='Select Name'])[1]");
    By selectsahil = By.xpath("(//span[.='Sahil Chauhan'])[3]");   
    By days = By.xpath("//input[@type='number']");
    By clicksave1 = By.xpath("(//button[.='SAVE'])[1]");
    
    
     
    public void addWaaarntyTemplate(String TemplateNamme, String Days) throws InterruptedException {
    	
    	Thread.sleep(1000);
    	driver.findElement(addtemplate).click();
    	Thread.sleep(1000);
    	driver.findElement(tempname).sendKeys(TemplateNamme);
    	Thread.sleep(1000);
    	driver.findElement(expandcomptemp).click();
    	Thread.sleep(1000);
    	driver.findElement(expandcompanies).click();
    	Thread.sleep(1000);
    	driver.findElement(selecthsm).click();
    	Thread.sleep(1000);
    	driver.findElement(expandname).click();
    	Thread.sleep(1000);
    	driver.findElement(selectsahil).click();
    	Thread.sleep(1000);
    	driver.findElement(days).sendKeys(Days);
    	driver.findElement(clicksave1).click();
    	    	
    }
    
    
    
    
    By editbtn = By.xpath("//a[@class='edit-btn-icon ng-star-inserted']");
    By editTempname = By.xpath("(//input[@id='tempname'])[2]");
    By editdays = By.xpath("//input[@name='duration']");
    By clicksave2 = By.xpath("(//button[.='SAVE'])[2]");
    
    public void editTemplate(String EditTemplateName, String EditDays) throws InterruptedException {
    	
    	Thread.sleep(1000);
    	driver.findElement(editbtn).click();
    	Thread.sleep(3000);
    	driver.findElement(editTempname).clear();
    	driver.findElement(editTempname).sendKeys(EditTemplateName);
    	Thread.sleep(1000);
    	driver.findElement(editdays).clear();
    	driver.findElement(editdays).sendKeys(EditDays);
    	driver.findElement(clicksave2).click();
    	
    	
    	
    }
    
    
    
    
    
    By deletetempbtn = By.xpath("//a[@class='delete-btn-icon ng-star-inserted']");
    By yesdeletetemp = By.xpath("//button[.='Yes, delete it!']");
    
    public void deletetemplate() {
    	driver.findElement(deletetempbtn).click();
    	driver.findElement(yesdeletetemp).click();
    	
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    ///////////////////////
    
    // Create Warranty
    
    public By craetewarranty = By.xpath("//span[.='Create']");

    By title = By.xpath("//input[@name='title']");
    By subcontractor = By.xpath("//span[.='Select Responsible Contractor']");
    By company = By.xpath("//div[.='Company']");
    By hsm = By.xpath("//span[@title='HSM Contech']");    
    By description = By.xpath("//textarea[@formcontrolname='description']");

    

    // ====== ACTIONS ======

    public void clickWarranty() {
        driver.findElement(Warrantticket).click();
    }

    public void clickCreateWarranty() {
        driver.findElement(craetewarranty).click();
    }

    public void addWarrantyDetails1(String Title, String Description) {
        driver.findElement(title).sendKeys(Title);     
        driver.findElement(subcontractor).click();
        driver.findElement(description).sendKeys(Description);
 }

    public void addWarrantyDetails2() {
  
    driver.findElement(company).click();
    driver.findElement(hsm).click();
    }
     
    
     
    
    public void fillMandatoryCustomFields() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Get ONLY mandatory fields
        List<WebElement> fields = driver.findElements(
                By.xpath("//div[@formarrayname='customItems']/div[.//span[contains(text(),'*')]]"));

        System.out.println("Mandatory Fields Found: " + fields.size());

        for (WebElement field : fields) {

            try {

                // Scroll current field into view
                js.executeScript(
                        "arguments[0].scrollIntoView({block:'center'});",
                        field);

                Thread.sleep(200);

                // ================= DROPDOWN =================
                List<WebElement> dropdowns = field.findElements(
                        By.cssSelector(".p-dropdown"));

                if (!dropdowns.isEmpty()) {

                    WebElement dropdown = dropdowns.get(0);

                    if (!dropdown.isDisplayed()) {
                        continue;
                    }

                    js.executeScript(
                            "arguments[0].scrollIntoView({block:'center'});",
                            dropdown);

                    js.executeScript("arguments[0].click();", dropdown);

                    WebElement panel = wait.until(
                            ExpectedConditions.visibilityOfElementLocated(
                                    By.xpath("//div[contains(@class,'p-dropdown-panel') and not(contains(@style,'display: none'))]")));

                    List<WebElement> options = panel.findElements(
                            By.xpath(".//li[@role='option' and not(contains(@class,'p-disabled'))]"));

                    if (!options.isEmpty()) {

                        js.executeScript(
                                "arguments[0].scrollIntoView({block:'nearest'});",
                                options.get(0));

                        js.executeScript("arguments[0].click();", options.get(0));

                        System.out.println("Dropdown selected");
                    }

                    continue;
                }

                // ================= INPUT / TEXTAREA =================
                List<WebElement> inputs = field.findElements(
                        By.xpath(".//input[not(@readonly)] | .//textarea"));

                if (!inputs.isEmpty()) {

                    WebElement input = inputs.get(0);

                    if (!input.isDisplayed() || !input.isEnabled()) {
                        continue;
                    }

                    String value = input.getAttribute("value");

                    // Skip if already filled
                    if (value != null && !value.trim().isEmpty()) {
                        continue;
                    }

                    js.executeScript(
                            "arguments[0].scrollIntoView({block:'center'});",
                            input);

                    input.click();

                    String type = input.getAttribute("type");

                    if ("number".equalsIgnoreCase(type)) {
                        input.sendKeys("123");
                    } else if ("date".equalsIgnoreCase(type)) {
                        input.sendKeys("01/01/2026");
                    } else {
                        input.sendKeys("Test123");
                    }

                    System.out.println("Text field filled");

                    continue;
                }



            } catch (Exception e) {
                System.out.println("Skipped field: " + e.getMessage());
            }
        }

        System.out.println("Mandatory custom fields completed.");
    }
    
    
    //////////////////////////////////
    
    
    By dropfile = By.xpath("//ngx-dropzone-label[.='Drop files here to upload']");
        
    public void uploadWarrantyAttachment() throws InterruptedException {
    	driver.findElement(dropfile).click();
    	Thread.sleep(2000);
    	WebElement upload = driver.findElement(By.id("file"));
        upload.sendKeys("C:\\File Types\\blank pdf.pdf");
    }
     
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    // click craete button
    
    By createwarranty = By.xpath("//button[normalize-space()='Create New Warranty']");
    
    
    public void clickCreateWarrantyBtn() throws InterruptedException {
    	driver.findElement(createwarranty).click();
    	 
    }
    
    		
    
    
    
    
    
    
    
    
  // update warranty 
    
   By warranty1 = By.xpath("//div[.='automation warranty 1']");
    
   public void getWarranty1() {
	   driver.findElement(warranty1).click();
   }
    
   By editBtn = By.xpath("//button[.=' Edit ']");
   
   public void clickEdit() {
	   driver.findElement(editBtn).click();
   }
    
   
   By updatetitle = By.xpath("//input[@formcontrolname='title']");
   
   public void editTitle(String edittitle) {
	   driver.findElement(updatetitle).clear();
	   driver.findElement(updatetitle).sendKeys(edittitle);
   }
   
    
   By updatebtn = By.xpath("//button[.=' Update Warranty ']");
   
   public void clickUpdateWarranty() {
	   driver.findElement(updatebtn).click();
   }
   
    
   
   
   // Suspend Resume Warranty 
   
   By suspendbtn = By.xpath("//span[.='Suspend Ticket']");
   By next = By.xpath("//button[@style='display: inline-flex;']");
   By select15 = By.xpath("//span[.='15']");
   By ok = By.xpath("//button[.='OK']");
   By yes = By.xpath("//button[.='Yes']");
   
   
   public void suspendWarranty() throws InterruptedException {
	  driver.findElement(suspendbtn).click();
	  Thread.sleep(2000);
	  driver.findElement(next).click();
	  driver.findElement(select15).click();
	  Thread.sleep(1000);	  
	  driver.findElement(ok).click();
	  driver.findElement(yes).click();
   }
   
        
   
   By resumebtn = By.xpath("//button[.='Resume Ticket']");
   By resumeyes = By.xpath("//button[.='Yes']");
   
   public void ResumeWarranty() {
	   
	   driver.findElement(resumebtn).click();
	   driver.findElement(resumeyes).click();
	   
   }
   
   
   
   
   
   
   // close warranty Ticket 
   
   
   By closebtn = By.xpath("//button[.=' Close ']");
   By closecomment = By.xpath("//textarea[@formcontrolname='closedComment']");
   
   
   public void closeWarranty1(String comment) {
	   driver.findElement(closebtn).click();
	   driver.findElement(closecomment).sendKeys(comment);
	   
   }
   
   
   By closewarranty = By.xpath("//button[.=' CLOSE WARRANTY ']");
  
   public void clickCloseWarranty() {
	  driver.findElement(closewarranty).click(); 
   }
   
   
    
   
   
   
   // delete warranty 
   
   By deletebtn = By.xpath("//a[@title='Delete Ticket']");   
   By yesdelete = By.xpath("//button[.='Yes, Delete it!']");
   
   public void deleteWarranty() {
	   driver.findElement(deletebtn).click();
	   driver.findElement(yesdelete).click();
   }
   
   
   By archive = By.xpath("//label[.='Archive']");
   
   public void clickArchive() {
	   driver.findElement(archive).click();
   }
   
   
   By pdelete = By.xpath("//a[@title='Delete Ticket']");  
   By yesdelete2 = By.xpath("//button[.='Yes, Delete it!']");
   
   
   public void permanentDeleteWarranty() throws InterruptedException {
	   driver.findElement(pdelete).click();
	   driver.findElement(yesdelete2).click();
	   Thread.sleep(2000);
   }
   
   By alltab = By.xpath("//label[.='All']");
   
   public void gotoAllTab() throws InterruptedException {
	   driver.findElement(alltab).click();
	   Thread.sleep(2000);
    }
   
   
   
   
   //////////////////////////////////////////////////////////////////////////
   
   
   
//   By warranty = By.id("menu8");
//	
//	public void gotoWarranty() {
//		driver.findElement(warranty).click();
//	}
	
	
	By importwarranty = By.xpath("//span[.='IMPORT']");
	
	public void clickImport() {
		driver.findElement(importwarranty).click();
	}
	
	
	By importfile = By.cssSelector("ngx-dropzone input[type='file']");
	public void importCloseoutExcel() {
		driver.findElement(importfile).sendKeys("C:\\Testing Data\\warranty_sample - BSW_THH_AI_Renovation.xlsx");
	}
	 

   By importbtn = By.xpath("//button[.=' Import Data ']");
	
	public void clickImportBtn() {
		driver.findElement(importbtn).click();
   
	}
   
   
   
   
   // close bulk
   

   By bulkclosebtn = By.xpath("//li[contains(@ngbtooltip,'Close')]");
   By bulkclosecomment = By.id("closedComment");
   By bulkclosewarrantybtn = By.xpath("//button[.=' CLOSE WARRANTY ']");
   
   
	public void  bulkClosewarranty(String bulkClosedWarranties) {
		driver.findElement(bulkclosebtn).click();
		driver.findElement(bulkclosecomment).sendKeys(bulkClosedWarranties);
		driver.findElement(bulkclosewarrantybtn).click();
	}
   
   
   
//	driver.findElement(By.xpath("//li[@ngbtooltip='Delete']")).click();	   
//	driver.findElement(By.xpath("//button[.='Yes, delete it!']")).click();
   
	
	// bulk delete and permanent delete
	
   By bulkwarrdelete = By.xpath("//li[@ngbtooltip='Delete']");
   By bulkwarryesdelete = By.xpath("//button[.='Yes, delete it!']");
   
   
   public void bulkdeletewarranties() {
	    driver.findElement(bulkwarrdelete).click();
		driver.findElement(bulkwarryesdelete).click();
  
	}
   
   
//   driver.findElement(By.xpath("//li[@ngbtooltip='Delete']")).click();	   
//	driver.findElement(By.xpath("//button[.='Yes, Delete it!']")).click();	
   
   By bulkpwarrdelete = By.xpath("//li[@ngbtooltip='Delete']");
   By bulkpwarryesdelete = By.xpath("//button[.='Yes, Delete it!']");
   
   
   public void bulkpermanentdeletewarranties() {
	    driver.findElement(bulkpwarrdelete).click();
		driver.findElement(bulkpwarryesdelete).click();
  
	}
    
    
    
}
    























