package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.BrowserUtils;

public class LogoVerificationTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = BrowserUtils.launchBrowser("firefox");
        driver.get("https://www.makemytrip.com/");
    }

    @Test
    public void verifyLogoPresence() {
    	BrowserUtils.waitAndClickByXpath(driver,"//span[@class='commonModal__close']",60);
//        driver.switchTo().frame("webklipper-publisher-widget-container-notification-frame");
//        driver.findElement(By.cssSelector("body")).click(); // dismiss popup if needed
//        driver.switchTo().defaultContent();
        boolean isLogoPresent = driver.findElements(By.cssSelector("img[alt='Make My Trip']")).size() > 0;
        assert isLogoPresent : "Logo not found!";
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}