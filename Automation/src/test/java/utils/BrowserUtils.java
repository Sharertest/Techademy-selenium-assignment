
	package utils;

	import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

	public class BrowserUtils {
	    public static WebDriver launchBrowser(String browserType) {
	        WebDriver driver = null;
	        if (browserType.equalsIgnoreCase("chrome")) {
	            WebDriverManager.chromedriver().setup();
	            driver = new ChromeDriver();
	        } else if (browserType.equalsIgnoreCase("firefox")) {
	            WebDriverManager.firefoxdriver().setup();
	            driver = new FirefoxDriver();
	        }
	        driver.manage().window().maximize();
	        return driver;
	        
	    }
	    
	    public static void waitAndClickByXpath(WebDriver driver, String xpath, long timeoutSeconds) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
	        el.click();
	    }
	    public static void waitAndEnterByXpath(WebDriver driver, String xpath, long timeoutSeconds,String Text) {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	        WebElement en = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
	        en.sendKeys(Text);
	        en.sendKeys(Keys.ENTER);
	    }
	    
	}


