package Pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.module.Input;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TasksPage {

	WebDriver driver;
	File file;
	FileInputStream fos;
	Robot robot;
	TasksPage task;
	WebDriverWait wait;
	
	
	//----------Scenario - 01----------//
	
	
	@FindBy(xpath ="//button[text()='Create']")
	WebElement CreateBtn;

	
	public TasksPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public TasksPage() {}


	public void clickCreateBtn() {
		CreateBtn.click();
	}
	
	
	//----------Scenario - 02----------//

	
	@FindBy(xpath="//input[@name='title']")
	WebElement Title;
	
	@FindBy(xpath="//div[@class='ui fluid selection dropdown']")
	WebElement Assign;
	
	@FindBy(xpath="//div[@name='company']/input[@class='search']")
	WebElement Company;
	
	@FindBy(xpath="//div[@name='case']/input[@class='search']")
	WebElement Case;
	
	@FindBy(xpath="//*[@id=\"main-content\"]/div/div[2]/form/div[6]/div[1]/div/div/input")
	WebElement Tags;
	
	@FindBy(xpath="//input[@name='completion']")
	WebElement completion;
	
	@FindBy(xpath="//div[@name='contact']")
	WebElement contact;
	
	@FindBy(css="div[name='deal']")
	WebElement Deal;
	
	@FindBy(css="textarea[name='description']")
	WebElement description;
	
	@FindBy(xpath="//input[@name='identifier']")
	WebElement Identifire;
	
	@FindBy(xpath="//button[text()='Save']")
	WebElement saveButton;
	
	@FindBy(xpath = "//div[@class='ui field']/div[@name='status']")
    WebElement StatusDropdown;

    @FindBy(xpath = "//div[@class='ui field']/div[@name='type']")
    WebElement TypeDropdown;

    @FindBy(xpath= "//div[@class='ui field']/div[@name='priority']")
    WebElement PriorityDropdown;
    
    @FindBy(xpath= "//label[text()='Due Date']/following::div[1]")
    WebElement DueDate;
   
    @FindBy(xpath= "//label[text()='Close Date']/following::div[1]")
    WebElement CloseDate;
  
	
	// Entering valid data using excel
		public void enterData() throws IOException, AWTException, InterruptedException {
			file = new File("src\\test\\resource\\Exceldata\\CreateTasksData.xlsx");
			fos = new FileInputStream(file);
	        
			
			// creating workbook
			Workbook workbook = new XSSFWorkbook(fos);
			
			// getting the required sheet by index number
			Sheet sheet = workbook.getSheetAt(0);
			
			// getting the required row
			Row row = sheet.getRow(1);
			robot = new Robot();
	        // Populating the form fields
	        Title.sendKeys(row.getCell(0).getStringCellValue());
	        Assign.click();
	        Thread.sleep(1000);
	        robot.keyPress(KeyEvent.VK_ENTER);
	        robot.keyRelease(KeyEvent.VK_ENTER);	        
	      
//	        Company.click();
//	        Thread.sleep(1000);
//	        Company.sendKeys(row.getCell(1).getStringCellValue());
//	        robot.keyPress(KeyEvent.VK_DOWN);
//	        Thread.sleep(1000);
//	        robot.keyPress(KeyEvent.VK_ENTER);
//	        Thread.sleep(1000);
	        
	        
	        Case.sendKeys(row.getCell(2).getStringCellValue());
	        robot.keyPress(KeyEvent.VK_DOWN);
	        Thread.sleep(1000);
	        robot.keyPress(KeyEvent.VK_ENTER);
	        Thread.sleep(1000);
	        
	        Tags.click();
	        Tags.sendKeys(row.getCell(3).getStringCellValue());
	        robot.keyPress(KeyEvent.VK_ENTER);
	        Thread.sleep(1000);

	        completion.sendKeys(String.valueOf((int)row.getCell(4).getNumericCellValue()));
	        robot.keyPress(KeyEvent.VK_ENTER);
	        Thread.sleep(1000); 

	        robot = new Robot();
	        StatusDropdown.click();
			Thread.sleep(1000);
			if(row.getCell(9).getStringCellValue().equalsIgnoreCase("Enquiring")) {
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);                    //press 1 time
			}
			else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("Reviewing")) {
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);                    //press 2 time
			}
			else if(row.getCell(9).getStringCellValue().equalsIgnoreCase("Awaiting input")) {
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);                   //press 3 time
			}
			robot.keyPress(KeyEvent.VK_ENTER);
		    Thread.sleep(1000);
	        
	        description.sendKeys(row.getCell(7).getStringCellValue());
	        robot.keyPress(KeyEvent.VK_ENTER);
	        Thread.sleep(1000);
	        
	        robot = new Robot();
	        PriorityDropdown.click();
			Thread.sleep(1000);
			if(row.getCell(10).getStringCellValue().equalsIgnoreCase("Low")) {
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);                    //press 1 time
			}
			else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("Normal")) {
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);                    //press 2 time
			}
			else if(row.getCell(10).getStringCellValue().equalsIgnoreCase("High")) {
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);                   //press 3 time
			}
			robot.keyPress(KeyEvent.VK_ENTER);
		    Thread.sleep(1000);
      

	        Identifire.sendKeys(row.getCell(8).getStringCellValue());
	        robot.keyPress(KeyEvent.VK_ENTER);
	        Thread.sleep(1000);
	        
	        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
	        Thread.sleep(2000);
	        
	        robot = new Robot();
	        TypeDropdown.click();
			Thread.sleep(1000);
			if(row.getCell(11).getStringCellValue().equalsIgnoreCase("General Support")) {
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);                    //press 1 time
			}
			else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("Customer Support")) {
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);                    //press 2 time
			}
			else if(row.getCell(11).getStringCellValue().equalsIgnoreCase("Technical Support")) {
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);
				robot.keyPress(KeyEvent.VK_DOWN);
				Thread.sleep(1000);                   //press 3 time
			}
			robot.keyPress(KeyEvent.VK_ENTER);
		    Thread.sleep(1000);
	        
//	        Deal.click();
//	        Thread.sleep(1000);
//	        Deal.sendKeys(row.getCell(6).getStringCellValue());
//	        robot.keyPress(KeyEvent.VK_DOWN);
//	        Thread.sleep(1000);
//	        robot.keyPress(KeyEvent.VK_ENTER);
//	        Thread.sleep(1000);

//	        contact.click();
//	        contact.sendKeys(row.getCell(5).getStringCellValue());
//	        robot.keyPress(KeyEvent.VK_DOWN);
//	        Thread.sleep(1000);
//	        robot.keyPress(KeyEvent.VK_ENTER);

	    
	    }
		
		public void dueDateCloseDate() throws InterruptedException {
			
			//DueDate
			  DueDate.click();
			  Thread.sleep(1000);
		        String y="2024";
				String m="July";
				String d="17";
				while(true)
				{String monthYear=driver.findElement(By.xpath
						("//div[@class='react-datepicker__current-month']"))
							.getText();   
					String arr[]=monthYear.split(" ");
					String month=arr[0];	// July
					String year=arr[1];		// 2024
					if(month.equalsIgnoreCase(m) && year.equalsIgnoreCase(y))
						break;
					else
					driver.findElement(By.xpath("//button[@aria-label='Next Month']"))
					.click();			// arrow button (go to next month)		
				}
				Thread.sleep(1000);
				// date
				driver.findElement(By.xpath("//div[@class='react-datepicker__day react-datepicker__day--017']")).click();
				
				// time
				driver.findElement(By.xpath("//li[text()='15:00']")).click();
				
				Thread.sleep(2000);
				
				// date 
//				List<WebElement> all=driver.findElements(By.xpath("//div[@class='react-datepicker__month-container']"));
//				for(WebElement e: all)
//				{
//				String date = e.getText();	//1  2  3
//				if(date.equals(d))
//				{
//					e.click();
//					break;
//				}
//				}
				
				//CloseDate
				CloseDate.click();
				  Thread.sleep(1000);
			        String yy="2024";
					String mm="July";
					String dd="31";
					while(true)
					{String monthYear=driver.findElement(By.xpath
							("//div[@class='react-datepicker__current-month']")).getText();   
						String arr[]=monthYear.split(" ");
						String month=arr[0];	// July
						String year=arr[1];		// 2024
						if(month.equalsIgnoreCase(mm) && year.equalsIgnoreCase(yy))
							break;
						else
						driver.findElement(By.xpath("//button[@aria-label='Next Month']"))
						.click();			// arrow button (go to next month)		
					}
					Thread.sleep(1000);
					// date
					driver.findElement(By.xpath("//div[@class='react-datepicker__day react-datepicker__day--031']")).click();
					
					// time
					driver.findElement(By.xpath("//li[text()='16:00']")).click();
				
		        
		}
		
		
		public void clickSaveButton() {
            saveButton.click();
        }

	
		//----------Scenario - 03----------//
		
		
		@FindBy(xpath="//*[@id=\"main-content\"]/div/div[2]/div/table/tbody/tr[1]/td[7]/a[1]/button")
		WebElement NewTaskeyeIcon;
		
		@FindBy(xpath="//div[text()='Title']")
		WebElement Title1;
		
		public void clickEyeIcon() throws InterruptedException {
			Thread.sleep(2000);
			NewTaskeyeIcon.click();
		}
		
		public void title1() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(Title1));
		}
		
		
		//----------Scenario - 04 ----------//
		
		
		@FindBy(xpath="//*[@id=\"main-content\"]/div/div[2]/div/table/tbody/tr[1]/td[7]/a[2]/button")
		WebElement NewTaskEditIcon;
		
		@FindBy(xpath="//div[@class='four wide field']")
		WebElement AccessBtn;
		
		@FindBy(xpath="//div[@class='twelve wide field']")
		WebElement SelectUserAccess;
		
		public void clickEdit() throws InterruptedException {
			Thread.sleep(2000);
			NewTaskEditIcon.click();	
		}
		
		public void clickAcces() throws InterruptedException {
			Thread.sleep(2000);
			AccessBtn.click();
		}
		
		public void selectAccessUser() throws InterruptedException, AWTException {
			robot = new Robot();
			SelectUserAccess.click();
			robot.keyPress(KeyEvent.VK_DOWN);
			Thread.sleep(1000);
		    robot.keyPress(KeyEvent.VK_ENTER);
		}
		
		
		
		//----------Scenario - 05 ----------//
		
		
		
		@FindBy(xpath="//*[@id=\"main-content\"]/div/div[2]/div/table/tbody/tr[1]/td[7]/button")
		WebElement NewTaskDeleteIcon;
		
		@FindBy(xpath="//button[@class='ui red button']")
		WebElement DeleteBtn;
			
		public void clickDelete() throws InterruptedException {
			Thread.sleep(1000);
			NewTaskDeleteIcon.click();	
		}
		
		public void clickRedDeleteBtn() throws InterruptedException {
			Thread.sleep(1000);
			DeleteBtn.click();	
		}
		
		public void confirmDelet() throws InterruptedException {
			try {
				driver.findElement(By.xpath("//a[text()='Tasks1']"));
				Assert.assertTrue(false);
			}catch(Exception e){
				Assert.assertTrue(true);
			}
		}
				
		
}
