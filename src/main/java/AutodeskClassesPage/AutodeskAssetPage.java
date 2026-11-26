package AutodeskClassesPage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutodeskAssetPage {

	
	
	WebDriver driver;

	// constructer
	public AutodeskAssetPage(WebDriver driver) {		
		this.driver = driver;		
	}
	
	
	By Asset = By.id("menu6");
	
	public void clickAsset() {
		driver.findElement(Asset).click();
	}
     
	
	By createbtn = By.xpath("//span[.='Create']");	
		
	public void clickCreate() {
		driver.findElement(createbtn).click();
	}
	
	 
	By assetname = By.xpath("//input[@placeholder='Assets Name*']");	 
	By duration = By.xpath("//select[@formcontrolname='warrantyDuration']");	
	By linkcloseout = By.id("dropdownAccordion1");	
	By warranties = By.xpath("(//tr[@class='ng-star-inserted'])[1]");	
	By selectitem = By.xpath("//div[@class='closeout-items']");
	
	
	
	public void createAsset1(String name) throws InterruptedException {
				 
		driver.findElement(assetname).sendKeys(name);
		
		 Select select = new Select(driver.findElement(duration));
		 Thread.sleep(1000);
		 select.selectByIndex(1); 
		
		 Thread.sleep(1000);
		 driver.findElement(linkcloseout).click();
		 Thread.sleep(1000);
		 driver.findElement(warranties).click();
		 Thread.sleep(1000);
		 driver.findElement(selectitem).click();
		 Thread.sleep(1000);
		 driver.findElement(linkcloseout).click();
		 
		 			 
	}
	
	 
	 //   custom field handle
	
	
	By customFields = By.xpath("//div[@formarrayname='customItems']");

	public void fillCustomFields() {

	    List<WebElement> fields = driver.findElements(customFields);

	    for (WebElement field : fields) {

	        // Handle Text Field
	        List<WebElement> textBox = field.findElements(By.tagName("input"));
	        if (!textBox.isEmpty()) {
	            textBox.get(0).sendKeys("1234");
	            continue;
	        }

	        // Handle Dropdown
	        List<WebElement> dropdown = field.findElements(By.tagName("select"));
	        if (!dropdown.isEmpty()) {
	            Select select = new Select(dropdown.get(0));
	            select.selectByIndex(1);
	            continue;
	        }

//	        // Handle Date Field
//	        List<WebElement> dateField = field.findElements(By.xpath(".//input"));
//	        if (!dateField.isEmpty()) {
//	            dateField.get(0).sendKeys("24-04-2026");
//	        }
	        
	        
	    }
	}
	
	
	  
	 
	By clickcreate = By.xpath("//button[.=' Create New Asset ']");
	
	public void clickCreateAsset() {
		driver.findElement(clickcreate).click();
	}
	
	
	
	
	
	By assetList = By.xpath("//tr[@class='thead-green toggle-row']");

	public List<WebElement> getAssetList() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(assetList));
	    return driver.findElements(assetList);
	}

	public void clickEdit() throws InterruptedException {
	    Thread.sleep(10000);
	    String desiredAssetName = "AUTOMATIONASSET1";
	    List<WebElement> Assets = getAssetList();
	 
	    for (int i = 0; i < Assets.size(); i++) {
	        WebElement Asset = Assets.get(i);
	        String AssetName = Asset.getText().trim();	      
	        if (AssetName.contains(desiredAssetName)) {	           
	            ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block: 'center'});", Asset);
	            Thread.sleep(500);
	            Asset.findElement(By.xpath(".//button[.//i[contains(@class,'fa-pencil')]]")).click();	         

	            break;
	        }
	    }
	}
	
	 
	
	
	By assetname2 = By.xpath("//input[@placeholder='Assets Name *']");
	By updateasset = By.xpath("//button[.=' Update Asset ']");
	
	public void editasset(String updatedName) {
			 
		driver.findElement(assetname2).clear();
		driver.findElement(assetname2).sendKeys(updatedName);		
		driver.findElement(updateasset).click();
		
	}
	
	 
	 
	 
	// delete asset 
	 
	 By yesdelete = By.xpath("//button[.='Yes, delete it!']");
	 	 
	 public void DeleteAsset() throws InterruptedException {
		    Thread.sleep(10000);
		    String desiredAssetName = "AUTOMATIONASSET1 UPDATED";
		    List<WebElement> Assets = getAssetList();
		 
		    for (int i = 0; i < Assets.size(); i++) {
		        WebElement Asset = Assets.get(i);
		        String AssetName = Asset.getText().trim();	      
		        if (AssetName.contains(desiredAssetName)) {	           
		            ((JavascriptExecutor) driver).executeScript(
		                "arguments[0].scrollIntoView({block: 'center'});", Asset);
		            Thread.sleep(500);
		            Asset.findElement(By.xpath(".//button[.//i[contains(@class,'fa-trash')]]")).click();	         

		            break;
		        }
		    }
		    driver.findElement(yesdelete).click();
		}
	 
	 
	
	   
	
	
}
