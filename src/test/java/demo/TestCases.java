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

    // Step 1: Navigate to Google Form
    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
    System.out.println("Navigated to the Google form");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    // Step 2: Fill in the Name input field
    WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.whsOnd.zHQkBf")));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nameField);
    nameField.sendKeys("Crio Learner");
    System.out.println("Typed name into input box");

    // Step 3: Fill in the "Why Automation" text area
    long epoch = System.currentTimeMillis();
    WebElement whyAutomation = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@aria-label='Your answer']")));
    whyAutomation.sendKeys("I want to be the best QA Engineer!" + epoch);
    System.out.println("Typed phrase into input box");

    // Step 4: Select experience radio button
    WebElement experience = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(@class,'docssharedWizToggleLabeledContainer') and .='0 - 2']")));
    experience.click();
    System.out.println("Clicked on Experience box");

    // Step 5: Select tools checkboxes
    System.out.println("Selected tools checkboxes");
    WebElement learnedInCrio1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Java']")));
    learnedInCrio1.click();
    WebElement learnedInCrio2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Selenium']")));
    learnedInCrio2.click();
    WebElement learnedInCrio3 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='TestNG']")));
    learnedInCrio3.click();

    // Step 6: Select title from dropdown
    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']")));
    dropdown.click();
    Thread.sleep(500);
    WebElement msOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[text()='Ms']")));
    msOption.click();
    System.out.println("Selected title");

    // Step 7: Enter date and time
    WebElement dateContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.o7cIKf")));
    WebElement dateInput = dateContainer.findElement(By.tagName("input"));
    LocalDate dateMinus7 = LocalDate.now().minusDays(7);
    String formattedDate = String.format("%02d-%02d-%d", dateMinus7.getDayOfMonth(), dateMinus7.getMonthValue(), dateMinus7.getYear());
    dateInput.clear();
    dateInput.sendKeys(formattedDate);

    WebElement timeContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.ocBCTb")));
    List<WebElement> timeInputs = timeContainer.findElements(By.tagName("input"));
    timeInputs.get(0).click(); timeInputs.get(0).clear(); timeInputs.get(0).sendKeys("7");
    timeInputs.get(1).click(); timeInputs.get(1).clear(); timeInputs.get(1).sendKeys("30");

    // Step 8: Submit form and verify confirmation message
    WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Submit')]")));
    submitButton.click();
    WebElement confirmationText = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(text(),'response') or contains(text(),'Thanks for your response, Automation Wizard!')]")));
    String actualText = confirmationText.getText();
    Assert.assertTrue(actualText.contains("Thanks for your response, Automation Wizard!"), "Form submission failed");

    System.out.println("Form submitted successfully");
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
