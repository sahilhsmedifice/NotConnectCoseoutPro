package AutodeskClassesTest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import AutodeskClassesPage.AutodeskCloseoutItemPage;
import CompantLevelClassesPage.GlobalData;

public class AutodeskCloseoutItemTest extends GlobalData {

	
	@Test(priority = 1)	
	public void ImportCloseoutItems() throws InterruptedException {

		Initialize();
		LoginCredentials();
		selectAutodeskProject();

		AutodeskCloseoutItemPage Import = new AutodeskCloseoutItemPage(driver);
	
		Import.gotoCloseoutTab();	
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(8000);
		Import.openImportModal();
		Import.importCloseoutExcel();
		
		Import.clickUploadFile();	 
		Thread.sleep(3000);
	 	
		Import.selectOmManual();
		Import.selectAsBuild();
		Import.uploadCloseout();
				
		System.out.println(getTooltipValidation());
		
		String actualText1 =  getTooltipValidation();
		Assert.assertEquals(actualText1, "Imported excel file updated successfully");
	
	
	}
	
	
 
	
	
	@Test(priority = 2)	
	public void BulkEditCloseoutItem() throws InterruptedException {
	
	
		AutodeskCloseoutItemPage BulKEdit = new AutodeskCloseoutItemPage(driver);
		Thread.sleep(5000);	
	    
	    WebElement selectAll = driver.findElement(
	        By.xpath("//th[@psortablecolumn='specSectionCombined']//input[@type='checkbox']")
	    );
	    
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", selectAll
	    );

	    Thread.sleep(2000);			  	 
				 	
		driver.findElement(By.xpath("//li[@ngbtooltip='Edit']")).click();	
		driver.findElement(By.xpath("//span[.='Select Type']")).click();	
		driver.findElement(By.xpath("//li[@aria-label='Warranties']")).click();		
		driver.findElement(By.xpath("//button[.='Submit']")).click();
		Thread.sleep(500);	
		System.out.println(getTooltipValidation());
		 
	
	}
	
	
	
	
	
	@Test(priority = 3)	
	public void BulkDeleteCloseoutItem() throws InterruptedException {
	
	
		AutodeskCloseoutItemPage BulkDelete = new AutodeskCloseoutItemPage(driver);
		Thread.sleep(5000);	
	    
	    WebElement selectAll = driver.findElement(
	        By.xpath("//th[@psortablecolumn='specSectionCombined']//input[@type='checkbox']")
	    );
	    
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", selectAll
	    );

	    Thread.sleep(2000);			  	 
		 
	    driver.findElement(By.xpath("//li[@ngbtooltip='Delete']")).click();	
	    driver.findElement(By.xpath("//button[.='Yes, delete it!']")).click();	
	    Thread.sleep(500);	
	    System.out.println(getTooltipValidation());
	    
	}
	
	
	
	
	
	@Test(priority = 4)	
	public void BulkPermanentDeleteCloseoutItem() throws InterruptedException {
	
	
		AutodeskCloseoutItemPage BulkPDelete = new AutodeskCloseoutItemPage(driver);
		Thread.sleep(3000);	
		
		driver.findElement(By.id("archiveCloseoutItems")).click();
		Thread.sleep(2000);	
	    
	    WebElement selectAll = driver.findElement(
	        By.xpath("//th[@psortablecolumn='specSectionCombined']//input[@type='checkbox']")
	    );
	    
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", selectAll
	    );

	    Thread.sleep(2000);			  	 
		 
	    driver.findElement(By.xpath("//li[@ngbtooltip='Delete']")).click();	
	    driver.findElement(By.xpath("//button[.='Yes, delete it!']")).click();	
	    Thread.sleep(500);	
	    System.out.println(getTooltipValidation());
	    
	}
	
	
	
	 
	
	
	
	
	
	
}
