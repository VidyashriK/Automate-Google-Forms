package demo;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import demo.wrappers.Wrappers;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases extends Wrappers {
    ChromeDriver driver;

    @Test
public void testCase01() throws InterruptedException {
    System.out.println("Navigated to the google form");
    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
    Thread.sleep(1000); // Sleep added for Crio check

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    System.out.println("Typed name into input box");
    WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.whsOnd.zHQkBf")));
    nameField.sendKeys("Crio Learner");

    System.out.println("Typed phrase into input box");
    WebElement whyAutomation = driver.findElement(By.xpath("//textarea[@aria-label='Your answer']"));
    whyAutomation.sendKeys("Automation testing using Selenium!");

    System.out.println("Clicked on Experience box");
    WebElement experience = driver.findElement(By.xpath("//label[contains(@class,'docssharedWizToggleLabeledContainer') and .='0 - 2']"));
    experience.click();

    System.out.println("Chose any of the Tools you are experienced in");
    WebElement learnedInCrio1 = driver.findElement(By.xpath("//div[@role='checkbox' and @aria-label='Java']"));
    learnedInCrio1.click();

    System.out.println("Chose how to be addressed option");
    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@role='listbox' or @aria-haspopup='listbox']")));
    dropdown.click();

    System.out.println("Entered correct time into time input");
    // Continue rest of your logic...
}


    @BeforeTest
    public void startBrowser() {
        WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        driver.quit();
    }
}
