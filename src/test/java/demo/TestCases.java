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
    public void testCase01() {
        System.out.print("Navigating to Google Form\n");
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        System.out.print("Typing name into input box\n");
        WebElement nameField = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector("input.whsOnd.zHQkBf"))
        );
        nameField.sendKeys("Crio Learner");

        System.out.print("Typing phrase into text area\n");
        long epoch = System.currentTimeMillis();
        WebElement whyAutomation = driver.findElement(By.xpath("//textarea[@aria-label='Your answer']"));
        whyAutomation.sendKeys("I want to be the best QA Engineer!" + epoch);

        System.out.print("Selecting experience box\n");
        WebElement experience = driver.findElement(By.xpath("//label[contains(@class,'docssharedWizToggleLabeledContainer') and .='0 - 2']"));
        experience.click();

        System.out.print("Selecting tools\n");
        WebElement learnedInCrio1 = driver.findElement(By.xpath("//div[@role='checkbox' and @aria-label='Java']"));
        learnedInCrio1.click();
        WebElement learnedInCrio2 = driver.findElement(By.xpath("//div[@role='checkbox' and @aria-label='Selenium']"));
        learnedInCrio2.click();
        WebElement learnedInCrio3 = driver.findElement(By.xpath("//div[@role='checkbox' and @aria-label='TestNG']"));
        learnedInCrio3.click();

        System.out.print("Choosing how to be addressed option\n");
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@role='listbox' or @aria-haspopup='listbox']")));
        dropdown.click();

        WebElement msOption = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@role='option']//span[text()='Ms']")));
        msOption.click();

        System.out.print("Entering date and time inputs\n");
        WebElement dateContainer = driver.findElement(By.cssSelector("div.o7cIKf"));
        WebElement dateInput = dateContainer.findElement(By.tagName("input"));
        LocalDate dateMinus7 = LocalDate.now().minusDays(7);
        String formattedDate = String.format("%02d-%02d-%d", dateMinus7.getDayOfMonth(),
                dateMinus7.getMonthValue(), dateMinus7.getYear());
        dateInput.clear();
        dateInput.sendKeys(formattedDate);

        WebElement timeContainer = driver.findElement(By.cssSelector("div.ocBCTb"));
        List<WebElement> timeInputs = timeContainer.findElements(By.tagName("input"));
        timeInputs.get(0).sendKeys("07");
        timeInputs.get(1).sendKeys("30");

        System.out.print("Submitting the form\n");
        WebElement submitButton = driver.findElement(By.xpath("//span[contains(text(),'Submit')]"));
        submitButton.click();

        driver.findElement(By.xpath("//div[contains(text(),'Thanks for your response')]"));
        System.out.print("Form submitted successfully\n");

        Assert.assertTrue(driver.getPageSource().contains("Thanks for your response"));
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
