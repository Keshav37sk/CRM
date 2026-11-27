package DriverSetup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
 
import io.github.bonigarcia.wdm.WebDriverManager;
 
public class BaseSteps {
	public static ChromeOptions chromeOptions;
	public static EdgeOptions edgeOptions;
	public static WebDriver driver;
	public static WebDriver getChromeDriver() {
		WebDriverManager.chromedriver().setup();
		chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("start-maximized");
		chromeOptions.addArguments("disable-notifications");
		chromeOptions.addArguments("disable-popup-blocking");
		driver = new ChromeDriver(chromeOptions);
		driver.get("https://freecrm.com/");
		return driver;
	}
	public static WebDriver getEdgeDriver() {
		WebDriverManager.edgedriver().setup();
		edgeOptions = new EdgeOptions();
		edgeOptions.addArguments("start-maximized");
		edgeOptions.addArguments("disable-notifications");
		edgeOptions.addArguments("disable-popup-blocking");
		driver = new EdgeDriver(edgeOptions);
		driver.get("https://freecrm.com/");
		return driver;
	}
	public static void shutDown() {
		driver.close();
	}
}