package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class LogInPage{
	WebDriver driver;
	WebDriverWait wait;
	Actions action;
	@FindBy(xpath="//span[text()='Log In']")
	WebElement loginOption;
	@FindBy(name="email")
	WebElement username;
	@FindBy(css="input[name=password]")
	WebElement password;
	@FindBy(xpath="//div[text()='Login']")
	WebElement loginBtn;
	@FindBy(xpath="//i[@class='tasks icon']")
	WebElement taskBtn;
	// Constructor
	public LogInPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	// Clicking login option on home screen
	public void clickLoginOptin()  {
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(loginOption)).click();
	}
	// Entering username and password
	public void enterCredentials(String uname, String pass) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(username)).sendKeys(uname);
		wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(pass);
	}
	// Clicking login button
	public void clickLoginBtn() {
		loginBtn.click();
	}
	
	public void clickTasksBtn() {
		taskBtn.click();
	}
 
}