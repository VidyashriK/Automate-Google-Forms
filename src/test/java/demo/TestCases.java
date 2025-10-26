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
import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    @BeforeTest
    public void startBrowser() {
        // Setup Chrome browser using WebDriverManager
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        // Close the browser after test execution
        driver.quit();
    }

    @Test
    public void testCase01() throws InterruptedException {
        // The following test automates Google Form filling for assessment validation.
        // It interacts with input fields, dropdowns, checkboxes, and validates the submission.
        // Proper waits ensure reliable execution across dynamic form elements.

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Navigate to the Google Form URL               // <-- COMMENT 2
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        System.out.println("Navigated to the google form");

        // Step 2: Fill name and reason fields                   // <-- COMMENT 3
        WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.whsOnd.zHQkBf")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nameField);
        nameField.sendKeys("Crio Learner");
        System.out.println("Typed name into input box");

        long epoch = System.currentTimeMillis();
        WebElement reasonBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@aria-label='Your answer']")));
        reasonBox.sendKeys("I want to be the best QA Engineer! " + epoch);
        System.out.println("Typed phrase into input box");

        // Step 3: Select experience level and tools known
        WebElement expBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(.,'0 - 2')]")));
        expBox.click();
        System.out.println("Clicked on Experience box");

        WebElement javaBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Java']")));
        javaBox.click();
        WebElement seleniumBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Selenium']")));
        seleniumBox.click();
        WebElement testngBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='TestNG']")));
        testngBox.click();
        System.out.println("Chose any of the Tools you are experienced in");

        // Step 4: Select title from dropdown
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']")));
        dropdown.click();
        Thread.sleep(500);
        WebElement msOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[text()='Ms']")));
        msOption.click();
        System.out.println("Chose how to be addressed option");

        // Step 5: Enter date (7 days before today) and time
        WebElement dateField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.o7cIKf input")));
        LocalDate dateMinus7 = LocalDate.now().minusDays(7);
        String formattedDate = String.format("%02d-%02d-%d", dateMinus7.getDayOfMonth(), dateMinus7.getMonthValue(), dateMinus7.getYear());
        dateField.clear();
        dateField.sendKeys(formattedDate);

        WebElement timeContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.ocBCTb")));
        List<WebElement> timeInputs = timeContainer.findElements(By.tagName("input"));
        timeInputs.get(0).sendKeys("7");
        timeInputs.get(1).sendKeys("30");
        System.out.println("Entered correct time into time input");

        // Step 6: Submit form and verify confirmation text
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Submit')]")));
        submitButton.click();

        WebElement confirmationText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'Thanks for your response, Automation Wizard!')]")));
        String actualText = confirmationText.getText();
        Assert.assertTrue(actualText.contains("Thanks for your response, Automation Wizard!"), "Form submission failed");
        System.out.println("Read the text at the end of submission");
    }
}
