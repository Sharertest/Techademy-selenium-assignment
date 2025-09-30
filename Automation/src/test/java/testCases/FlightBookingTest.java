package testCases;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import utils.BrowserUtils;

public class FlightBookingTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = BrowserUtils.launchBrowser("chrome");
        driver.get("https://www.makemytrip.com/");
    }
  

    @Test
    public void bookOneWayFlight()  {
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
		 * "//span[@class='commonModal__close']")));
		 */
    	BrowserUtils.waitAndClickByXpath(driver,"//span[@class='commonModal__close']",60);
    	BrowserUtils.waitAndClickByXpath(driver,"//span[text()='Flights']",60);
    	BrowserUtils.waitAndClickByXpath(driver,"//li[@data-cy='oneWayTrip']",60);
    	BrowserUtils.waitAndClickByXpath(driver,"//label[@for='fromCity']",60);
    	BrowserUtils.waitAndEnterByXpath(driver,"//input[@placeholder='From']",60,"New Delhi");
    	BrowserUtils.waitAndClickByXpath(driver,"(//span[contains(text(), 'New Delhi')])[1]",60);
    	BrowserUtils.waitAndClickByXpath(driver,"//input[@id='toCity']",60);
    	BrowserUtils.waitAndEnterByXpath(driver,"//input[@placeholder='To']",60,"Mumbai");
    	BrowserUtils.waitAndClickByXpath(driver,"//*[@id='react-autowhatever-1-section-0-item-0']//p/span/span",60);
    	//BrowserUtils.waitAndClickByXpath(driver,"(//p/span[contains(text(), 'Mumbai')])[1]",120);
    	//waitAndEnterByXpath(driver,"//input[@placeholder='To']",60,"Mumbai");
        //driver.findElement(By.xpath("//span[text()='Flights']")).click();	
       // driver.findElement(By.xpath("//li[@data-cy='oneWayTrip']")).click();

        //WebElement from = driver.findElement(By.xpath("//label[@for='fromCity']"));
        //from.click();
       // WebElement fromInput = driver.findElement(By.xpath("//input[@placeholder='From']"));
       // fromInput.sendKeys("Delhi");

        //WebElement toInput = driver.findElement(By.xpath("//input[@placeholder='To']"));
        //toInput.sendKeys("Mumbai");

        // Add waits and selection logic as needed
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}