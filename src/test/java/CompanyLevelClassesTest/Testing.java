package CompanyLevelClassesTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import CompantLevelClassesPage.GlobalData;
import NotConnectClassesPage.CloseoutPage;

public class Testing extends GlobalData {

	
	
	@Test(priority = 1)	
	public void ImportCloseoutItems() throws Exception {

		Initialize();
		LoginCredentials();		
		
		Thread.sleep(5000);
		String desiredProjectName = "2017016 - MRMC-PARKING GARAGE";
		List<WebElement> Projects = getProjectList();

		for (int i = 0; i < Projects.size(); i++) {
			WebElement Project = Projects.get(i);
			String UserName = Project.getText();

			if (UserName.contains(desiredProjectName)) {
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", Project);
				Thread.sleep(500);
				Project.click();
				break;
			}
		}
		
		
		Thread.sleep(4000);
     driver.findElement(By.id("link5")).click();
		
	driver.findElement(By.xpath("(//tr[@class='text-center ng-star-inserted'])[1]")).click();
	
	
		
		

	WebElement chooseFiles = driver.findElement(By.xpath("//button[.='Choose Files']"));

	((JavascriptExecutor) driver).executeScript(
	    "arguments[0].scrollIntoView({block:'center'});",
	    chooseFiles
	);

	Thread.sleep(3000);
	chooseFiles.click();	
		
//	uploadFile();
	
	
	
	
	
	
	
	
	
		
		
		
		
		
		
		
		
 
	
	
	}
	
	 
	
	
	
	
	
}
