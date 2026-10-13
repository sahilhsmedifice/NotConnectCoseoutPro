package AutodeskClassesPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AutodeskSyncDataValidatePage {

	
	

	WebDriver driver;

	// constructer
	public AutodeskSyncDataValidatePage(WebDriver driver) {		
		this.driver = driver;		
	}
	
	
	By clickdawings = By.id("menu1");
	
	public void gotodrawings() {
		driver.findElement(clickdawings).click();
	}
	
	
	
    By clickspec = By.id("menu13");
	
	public void gotospecification() {
		driver.findElement(clickspec).click();
	}
	
	
   By clickrfi = By.id("menu2");
	
	public void gotoRfi() {
		driver.findElement(clickrfi).click();
	}
	
	  By clickSubmittals = By.id("menu3");
		
		public void gotoSubmittals() {
			driver.findElement(clickSubmittals).click();
		}
	 
	
	
	
	
}
