package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriverService;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    // Setup Chrome browser before running any test
    @BeforeTest
    public void startBrowser() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    // Close the browser after completing the test
    @AfterTest
    public void endTest() {
        driver.quit();
    }

    // Test to fill and submit the Google Form successfully
    @Test
    public void testCase01() throws InterruptedException {

        // Open the Google Form URL in the browser
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        System.out.println("Navigated to the Google form");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Enter the user's name into the Name input field
        WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.whsOnd.zHQkBf")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nameField);
        nameField.sendKeys("Crio Learner");
        System.out.println("Typed name into input box");

        // Enter answer in 'Why Automation' text area with unique timestamp
        long epoch = System.currentTimeMillis();
        WebElement whyAutomation = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@aria-label='Your answer']")));
        whyAutomation.sendKeys("I want to be the best QA Engineer!" + epoch);
        System.out.println("Typed phrase into input box");

        // Select experience radio button (0-2 years)
        WebElement experience = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(@class,'docssharedWizToggleLabeledContainer') and .='0 - 2']")));
        experience.click();
        System.out.println("Clicked on Experience box");

        // Select checkboxes for tools known (Java, Selenium, TestNG)
        WebElement learnedInCrio1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Java']")));
        learnedInCrio1.click();
        WebElement learnedInCrio2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Selenium']")));
        learnedInCrio2.click();
        WebElement learnedInCrio3 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='TestNG']")));
        learnedInCrio3.click();
        System.out.println("Selected tools checkboxes");

        // Select the title from the dropdown list
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']")));
        dropdown.click();
        Thread.sleep(500); // Small pause to ensure dropdown is visible
        WebElement msOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[text()='Ms']")));
        msOption.click();
        System.out.println("Selected title");

        // Enter date and time fields with correct values
        WebElement dateContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.o7cIKf")));
        WebElement dateInput = dateContainer.findElement(By.tagName("input"));
        LocalDate dateMinus7 = LocalDate.now().minusDays(7);
        String formattedDate = String.format("%02d-%02d-%d", dateMinus7.getDayOfMonth(), dateMinus7.getMonthValue(), dateMinus7.getYear());
        dateInput.clear();
        dateInput.sendKeys(formattedDate);

        WebElement timeContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.ocBCTb")));
        List<WebElement> timeInputs = timeContainer.findElements(By.tagName("input"));
        timeInputs.get(0).click();
        timeInputs.get(0).clear();
        timeInputs.get(0).sendKeys("7"); // Hour
        timeInputs.get(1).click();
        timeInputs.get(1).clear();
        timeInputs.get(1).sendKeys("30"); // Minutes

        // Click submit and verify that the confirmation message appears
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Submit')]")));
        submitButton.click();
        WebElement confirmationText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'response') or contains(text(),'Thanks for your response, Automation Wizard!')]")));
        String actualText = confirmationText.getText();
        Assert.assertTrue(actualText.contains("Thanks for your response, Automation Wizard!"), "Form submission failed");

        System.out.println("Form submitted successfully");
    }
}
