package StepDefination;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
 
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import DriverSetup.BaseSteps;
import Pages.LogInPage;
import Pages.TasksPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
 
 
public class TasksTest {
	static WebDriver driver;
	LogInPage page;
	TasksPage tasks;
	
	
	@Given("User is on home page")
	public void user_is_on_home_page() {
		 driver=BaseSteps.getChromeDriver();
	}
	@When("User clicks the login option")
	public void user_clicks_the_login_option() {
		page = new LogInPage(driver);
		page.clickLoginOptin();
	}
	@And("User enters valid username and password")
	public void user_enters_valid_username_and_password(DataTable dataTable) {
		List<List<String>> list = dataTable.cells();
	    page.enterCredentials(list.get(1).get(0), 
	    					  list.get(1).get(1));
	}
	@And("Clicks on login option")
	public void clicks_on_login_option() {
	    page.clickLoginBtn();
	}
	@Then("Login successful")
	public void login_successful() {
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='close icon']"))).click();
		String url = "https://ui.cogmento.com/";
	    Assert.assertEquals(url, driver.getCurrentUrl());
	}
	@When("User clicks on tasks option")
	public void user_clicks_on_tasks_option() {
	    page.clickTasksBtn();
	}

	@Then("user should navigate to the Tasks page")
	public void user_should_navigate_to_the_tasks_page() {
	    Assert.assertTrue(driver.findElement(By.xpath("//div[@id='dashboard-toolbar']/child::div/child::span")).isDisplayed());
	    
	}
 

	

	//-------------- Scenario - 01 ---------------//
	
	@When("user click on create button")
	public void user_click_on_create_button() {
	   tasks = new TasksPage(driver);
	   tasks.clickCreateBtn();
	}
	
	@Then("user should see a form to create a new task")
	public void user_should_see_a_form_to_create_a_new_task() {
		Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Create new Task']")).isDisplayed());
	}
	
	
	
	//-------------- Scenario - 02 ---------------//
	

	
	@When("user click on the Create Task button")
	public void user_click_on_the_create_task_button() {
		tasks = new TasksPage(driver);
		   tasks.clickCreateBtn();
	}
	
	@Then("user should see the Create new Task form")
	public void user_should_see_the_create_new_task_form() {
		Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Create new Task']")).isDisplayed());
	}
	
	@Then("user fill the task details from Excel file")
	public void user_fill_the_task_details_from_excel_file() throws IOException, AWTException, InterruptedException {
		tasks.enterData();
	}
	
	@Then("user select the due date and close date from the date picker")
	public void user_select_the_due_date_from_the_date_picker() throws InterruptedException {
	    tasks.dueDateCloseDate();
	}
	
	@Then("user click the Save button")
	public void user_click_the_save_button() {
		tasks.clickSaveButton();
	}
	
	@Then("the new task should be created successfully")
	public void the_new_task_should_be_created_successfully() {
		tasks = new TasksPage(driver);
		tasks.title1();
		Assert.assertTrue(driver.findElement(By.xpath("//div[text()='Title']")).isDisplayed());
	}

	
	//-------------- Scenario - 03 ---------------//

	
	@When("user click on the eye icon of newly created task")
	public void user_click_on_the_eye_icon_of_newly_created_task() throws InterruptedException {
		tasks = new TasksPage(driver);
	    tasks.clickEyeIcon();
	}

	@Then("user should see the task details page")
	public void user_should_see_the_task_details_page() {
		tasks = new TasksPage(driver);
		tasks.title1();
		Assert.assertTrue(driver.findElement(By.xpath("//div[text()='Title']")).isDisplayed());

	}
	
	
	//-------------- Scenario - 04 ---------------//
	
	
	@When("user click on the Edit icon of newly created task")
	public void user_click_on_the_edit_icon_of_newly_created_task() throws InterruptedException{
		tasks = new TasksPage(driver);
	    tasks.clickEdit();
	   
	}

	@Then("user should navigate to edit task page")
	public void user_should_navigate_to_edit_task_page() throws InterruptedException {
		Thread.sleep(2000);
		Assert.assertTrue(driver.findElement(By.xpath("//label[.='Title']")).isDisplayed());
	}

	@Then("user click on Accecss button and make it private")
	public void user_click_on_accecss_button_and_make_it_private() throws InterruptedException {
	   tasks.clickAcces();
	   Thread.sleep(1000);
	}

	@Then("user select allowed access")
	public void user_select_allowed_access() throws InterruptedException, AWTException {
	   tasks.selectAccessUser();
	}

	@Then("user click on save button")
	public void user_click_on_save_button() {
		tasks.clickSaveButton();
	}

	@Then("the user should see the Edited task details page")
	public void the_user_should_see_the_edited_task_details_page() throws InterruptedException {
		Thread.sleep(2000);
		Assert.assertTrue(driver.findElement(By.xpath("//div[.='Access']")).isDisplayed());
	}
	
	
	//-------------- Scenario - 05 ---------------//
	
	
	
	@When("user click on delete icon of newly created task")
	public void user_click_on_delete_icon_of_newly_created_task() throws InterruptedException {
		tasks = new TasksPage(driver);
	    tasks.clickDelete();
	}

	@Then("user get Pop-up message of Confirm Deletion")
	public void user_get_pop_up_message_of_confirm_deletion() throws InterruptedException {
		Thread.sleep(2000);
		Assert.assertTrue(driver.findElement(By.xpath("//div[.='Confirm Deletion']")).isDisplayed());
	}

	@And("user click on delete button")
	public void user_click_on_delete_button() throws InterruptedException {
		tasks.clickRedDeleteBtn();
	}

	@Then("task should be delete")
	public void task_should_be_delete() throws InterruptedException {
	    tasks.confirmDelet();
	}
	
	//------- Screen Shot Logic --------//
	
	
	@AfterStep
	public static void closedown(Scenario scenario) {
		//{
			//if(scenario.isFailed()){                             //only for invalid Screen Shot
		//}
		TakesScreenshot ts = (TakesScreenshot)driver;
		final byte[] src = ts.getScreenshotAs(OutputType.BYTES) ;
		scenario.attach(src, "image/png", scenario.getName());
	}

	

}