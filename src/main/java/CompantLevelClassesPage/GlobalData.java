package CompantLevelClassesPage;

import java.awt.AWTException;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GlobalData {
	 
public static WebDriver driver;

	public void Initialize() {
		
		driver = new ChromeDriver();
		
//		driver = new SafariDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://web.closeout-pro.com/login");      // Production
		
	//	driver.get("https://closeout-pro.info/login");          //  UAT
		
	//	driver.get("https://mongoweb.closeout-test.in/login");  //  Test
	 
		
	}
	
	
	public void LoginCredentials() throws InterruptedException {	
		LoginPage login = new LoginPage(driver);
		login.Login("Sahil.chauhan@hsmedifice.com", "Test@1234");		
	 
//		Thread.sleep(4000);
//		driver.findElement(By.xpath("(//button[.=' Cancel '])[1]")).click();
	}
	
	
	
	
	
	 
	public void ProfileDropdown() {
		driver.findElement(By.cssSelector(".fa.fa-angle-down")).click();
		
	}
	
	
	public void Logout() throws InterruptedException {
		driver.findElement(By.cssSelector(".fa.fa-angle-down")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[.=' Log out']")).click();
	}
	
	
	
	
	
	
	 
	 
	By projectList = By.xpath("//div[@class='col-12 col-sm-6 col-lg-4 col-xl-3 mb-4 ng-star-inserted']");

	public List<WebElement> getProjectList() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(projectList));
	    return driver.findElements(projectList);
	}
	
	


	
	public void selectProject() throws InterruptedException{
	
		Thread.sleep(10000);
	String desiredProjectName = "123 - NotConnect Automation Project";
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
	
}	
	
	
	
	public void selectAutodeskProject() throws InterruptedException{
		
		Thread.sleep(10000);
	String desiredProjectName = "SKG2025-07 - BSW THH AI Renovation";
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
	
}	
	
	
	
	
	public void UploadFileRobot() throws InterruptedException, AWTException {
		
		
	//  Wait properly (popup needs time)
			 Thread.sleep(5000);

			 // Bring focus to file dialog (VERY IMPORTANT)
			 Robot robot = new Robot();
			 robot.delay(7000);

			 // copy file path            "C:\Testing Data\blank pdf.pdf"
			 StringSelection file = new StringSelection("C:\\Testing Data\\blank pdf.pdf");
			 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(file, null);

			 // CTRL + V (paste)
			 robot.keyPress(KeyEvent.VK_CONTROL);
			 robot.keyPress(KeyEvent.VK_V);

			 robot.keyRelease(KeyEvent.VK_V);
			 robot.keyRelease(KeyEvent.VK_CONTROL);

			 // small delay before enter
			 robot.delay(5000);

			 // press ENTER
			 robot.keyPress(KeyEvent.VK_ENTER);
			 robot.keyRelease(KeyEvent.VK_ENTER);
			 
			 Thread.sleep(5000);
				 
		
		
	}
	
	
	
	



//public void uploadFile() throws Exception {
//
//    Process process = Runtime.getRuntime().exec(
//        "C:\\Users\\Laptop\\Documents\\UploadFile.exe"
//    );
//
//    int exitCode = process.waitFor();
//
//    System.out.println("AutoIt Exit Code: " + exitCode);
//
//    if (exitCode != 0) {
//        throw new RuntimeException("AutoIt file selection failed");
//    }
//
//   
//}


 
	
	
	
	
	
	
	By successMessage = By.cssSelector(".swal2-title");

	public String getTooltipValidation() {
	    return driver.findElement(successMessage).getText();
	}
	
	
	 
	 
	
	
	
	
}



