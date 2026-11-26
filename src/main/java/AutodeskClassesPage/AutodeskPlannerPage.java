package AutodeskClassesPage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutodeskPlannerPage {

	
	
	
	
	WebDriver driver;

	// constructer
	public AutodeskPlannerPage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	By planner = By.id("menu11");
	
	public void clickPlanner() {
		driver.findElement(planner).click();
	}
	
	
	// craete task
	
	
	By createchecklist1 = By.xpath("//button[.='Create Checklist ']");	
	By checklistname = By.xpath("//span[.='Select Checklist']");
	By addnewchecklist = By.xpath("//span[.='Add New Checklist']");
	By enternamechecklist = By.xpath("//input[@placeholder='e.g. Pre-construction Safety Check']");
	By entertaskname = By.xpath("//input[@placeholder='Enter task description...']");
	By savechecklist = By.xpath("//span[.='Save Checklist']");
	
	
	 
	public void createChecklist1(String ChecklistName, String TaskName) throws InterruptedException {
		
		driver.findElement(createchecklist1).click();
		Thread.sleep(2000);
		driver.findElement(checklistname).click();
		driver.findElement(addnewchecklist).click();		
		driver.findElement(enternamechecklist).sendKeys(ChecklistName);
		driver.findElement(entertaskname).sendKeys(TaskName);		
		driver.findElement(savechecklist).click();
	}
	
	
	By assignuserbtn = By.xpath("//button[@title='Assign User']");
	By selecthsmcontech = By.xpath("//span[.=' HSM Contech ']");
	By selectsahil = By.xpath("//label[.=' Sahil Chauhan ']");
	By saveuserclick = By.xpath("//button[.='Save']");
	 
		public void assignUser() throws InterruptedException {			
			driver.findElement(assignuserbtn).click();
			Thread.sleep(1000);
			driver.findElement(selecthsmcontech).click();
			Thread.sleep(1000);
			driver.findElement(selectsahil).click();
			driver.findElement(saveuserclick).click();
		 
		}
	
	 
	
	By calenderopen = By.xpath("//div[@class='calendar-wrapper']");
	By nextmonth = By.xpath("//button[@style='display: inline-flex;']");
	By selectdate2  = By.xpath("(//span[.='2'])[1]");
	By savedateclick2 = By.xpath("//button[.='Save']");
	
    By createchecklist2 = By.xpath("//button[.='Create Checklist']");
    
	
    public void selectDateandCraeteChecklist() throws InterruptedException {
		
		driver.findElement(calenderopen).click();
		Thread.sleep(1000);
		driver.findElement(nextmonth).click();
		Thread.sleep(1000);
		driver.findElement(selectdate2).click();
		driver.findElement(savedateclick2).click();	 
		Thread.sleep(2000);
		driver.findElement(createchecklist2).click();
	}
	
	
     
    
    
    
    
    
    
    
    
   // edit task
    
    
    
    By checklistlist = By.xpath("//tr[@class='grouped-row ng-star-inserted']");

	public List<WebElement> getChecklistList() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(checklistlist));
	    return driver.findElements(checklistlist);
	}

	public void clickEdit() throws InterruptedException {
	    Thread.sleep(10000);
	    String desiredChecklistName = "Test Automation Checklist";
	    List<WebElement> Checklists = getChecklistList();
	 
	    for (int i = 0; i < Checklists.size(); i++) {
	        WebElement Checklist = Checklists.get(i);
	        String AssetName = Checklist.getText().trim();	      
	        if (AssetName.contains(desiredChecklistName)) {	           
	            ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block: 'center'});", Checklist);
	            Thread.sleep(500);
	            Checklist.findElement(By.xpath("./td[5]/div/button[1]")).click();	         

	            break;
	        }
	    }
	}
    
     
    
    
    By adddescription = By.xpath("//textarea[@formcontrolname='description']");
    By editchecklist =  By.xpath("//button[.='Edit Checklist']");
    
    
    public void editChecklist(String description) throws InterruptedException {
    	    	
    	Thread.sleep(2000);
    	driver.findElement(adddescription).sendKeys(description);
    	driver.findElement(editchecklist).click();
    	
    	
    }
    
    
    
    
    // add comments 
    
    
    By textcomment = By.xpath("//textarea[@name='message']");  
    By sendbtn = By.xpath("//button[@class='comment-send-btn']");
    By closepanel = By.xpath("//i[@class='pi pi-times']");
     
    
    public void clickComment() throws InterruptedException {
	    Thread.sleep(10000);
	    String desiredChecklistName = "Test Automation Checklist";
	    List<WebElement> Checklists = getChecklistList();
	 
	    for (int i = 0; i < Checklists.size(); i++) {
	        WebElement Checklist = Checklists.get(i);
	        String AssetName = Checklist.getText().trim();	      
	        if (AssetName.contains(desiredChecklistName)) {	           
	            ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block: 'center'});", Checklist);
	            Thread.sleep(500);
	            Checklist.findElement(By.xpath("./td[5]/div/button[3]")).click();	         

	            break;
	        }
	    }
	}
    
     
     
    
   public void addTaskComment(String comment) throws InterruptedException {
    	
   	 
    	Thread.sleep(2000);
    	driver.findElement(textcomment).sendKeys(comment);
    	Thread.sleep(1000);
    	driver.findElement(sendbtn).click();
    	Thread.sleep(3000);
    	driver.findElement(closepanel).click();
    	Thread.sleep(2000);
    }
    
    
    
    // delete checklist
    
    By deletebtn = By.xpath("//button[@mattooltip='Delete']");   
    By yesdelete = By.xpath("//button[.='Yes, Delete']");
    
    
    public void clickdelete() throws InterruptedException {
	    Thread.sleep(10000);
	    String desiredChecklistName = "Test Automation Checklist";
	    List<WebElement> Checklists = getChecklistList();
	 
	    for (int i = 0; i < Checklists.size(); i++) {
	        WebElement Checklist = Checklists.get(i);
	        String AssetName = Checklist.getText().trim();	      
	        if (AssetName.contains(desiredChecklistName)) {	           
	            ((JavascriptExecutor) driver).executeScript(
	                "arguments[0].scrollIntoView({block: 'center'});", Checklist);
	            Thread.sleep(500);
	            Checklist.findElement(By.xpath("./td[5]/div/button[2]")).click();	         

	            break;
	        }
	    }
	}
    
     
    
    public void deleteChecklist() throws InterruptedException {
    	    
    	Thread.sleep(2000);	
    	driver.findElement(yesdelete).click();
    	
    }
    
    
    // Task module
    
    
    By taskstab = By.xpath("//div[.=' Tasks ']");  //click
    
    
    public void gotoTaskTab() {
    	driver.findElement(taskstab).click();
    }
     
    
    // Create Task
    
    
    By ceatetaskbtn = By.xpath("//button[.='Create Task ']"); 
    By taskname = By.xpath("//input[@placeholder='Enter task name']");   //sendkeys
    By opencompanies = By.xpath("//span[.=' Select Assignee ']");   
    By selecthsmcontech2 = By.xpath("//div[.='HSM Contech']");
    By selectsahil2 = By.xpath("(//span[.='Sahil Chauhan'])[3]");
    By closecompanies = By.xpath("//i[@class='fa fa-chevron-down assign-arrow2 rotated']");
    
    By createtask = By.xpath(" //button[.=' Create Task ']");
         
    
    public void craeteTask(String TaskName) throws InterruptedException {
    	
    	driver.findElement(ceatetaskbtn).click();  	
    	driver.findElement(taskname).sendKeys(TaskName);  	
    	Thread.sleep(2000);
    	driver.findElement(opencompanies).click();  
    	Thread.sleep(3000);
    	driver.findElement(selecthsmcontech2).click();  
    	Thread.sleep(2000);
    	driver.findElement(selectsahil2).click();  
    	Thread.sleep(1000);
    	driver.findElement(closecompanies).click();   	
    	driver.findElement(createtask).click();
    	
    	
    }
    
    
    
    
    // Update Task
    
    
    By edittaskbtn = By.xpath("//button[@mattooltip='Edit Task']");
    By tasknameedit = By.xpath("//input[@placeholder='Enter task name']");
    By updatetaskbtn = By.xpath("//button[.=' Update Task ']");
    
    
  public void updateTask(String EditTaskName) throws InterruptedException {
     	 	
	  driver.findElement(edittaskbtn).click();  
	  driver.findElement(tasknameedit).clear();
	  driver.findElement(tasknameedit).sendKeys(EditTaskName); 
    	Thread.sleep(2000);
      driver.findElement(updatetaskbtn).click();  
     	
    }
    
  
  
  
    //   add comment in task
    
  By taskcommentbtn = By.xpath("//button[@mattooltip='View Comments']");
  By entertaskcommnet = By.xpath("//textarea[@name='message']");
  By sendBtn = By.xpath("//button[@class='comment-send-btn']");
  
  
  public void enterTaskComment(String taskcomment) throws InterruptedException {
   	 	
	    driver.findElement(taskcommentbtn).click();  	
	    Thread.sleep(1000);
	    driver.findElement(entertaskcommnet).sendKeys(taskcomment); 
     	Thread.sleep(1000);
    	driver.findElement(sendBtn).click();  
    	Thread.sleep(3000);
    	driver.findElement(closepanel).click();
    	Thread.sleep(2000);
  }
  
    
    
    
    
    // Delete task 
  
  By deletetaskbtn = By.xpath("//button[@mattooltip='Delete Task']");
  By yesdeletetask = By.xpath("//button[.='Yes, Delete']");
  
  
  public void deleteTask() {
	  driver.findElement(deletetaskbtn).click();
	  driver.findElement(yesdeletetask).click();
  }
    
    
    
    
    
    
    
    
    
    
    
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
