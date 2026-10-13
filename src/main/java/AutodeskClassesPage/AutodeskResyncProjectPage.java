package AutodeskClassesPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AutodeskResyncProjectPage {

	
	 

	
	WebDriver driver;

	// constructer
	public AutodeskResyncProjectPage(WebDriver driver) {		
		this.driver = driver;		
	}
	
	
	By clicksetting = By.id("menu9");
	By clicksyncsetting = By.xpath("//span[.='Sync Settings']");
	 
	
	public void gotoSetting() {		
		driver.findElement(clicksetting).click();
		driver.findElement(clicksyncsetting).click();
	}
	
	
	
	By clickcompleteproject = By.xpath("//button[.='Sync Complete Projects']");	
	By yesresync = By.xpath("//button[.='Yes, start resync']");
	
	public void clickSyncCompleteProject() {
	   			
		driver.findElement(clickcompleteproject).click();		
		driver.findElement(yesresync).click();
		 
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
}

	
	
	
	
	
	
 
	
	
	
	
	
	
	
	
	

