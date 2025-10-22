package demo;

// Test Case: Automate Google Form Submission
// Author: Crio Learner
// Description: This script automates filling out and submitting a sample Google Form.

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
        // Launch Chrome browser
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        // Close the browser
        driver.quit();
    }

    @Test
    public void testCase01() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Navigate to the Google Form
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        System.out.println("Navigated to the google form");

        // Step 2: Enter name
        WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.whsOnd.zHQkBf")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nameField);
        nameField.sendKeys("Crio Learner");
        System.out.println("Typed name into input box");

        // Step 3: Enter reason for learning automation
        long epoch = System.currentTimeMillis();
        WebElement whyAutomation = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@aria-label='Your answer']")));
        whyAutomation.sendKeys("I want to be the best QA Engineer! " + epoch);
        System.out.println("Typed phrase into input box");

        // Step 4: Select experience level
        WebElement experience = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(@class,'docssharedWizToggleLabeledContainer') and .='0 - 2']")));
        experience.click();
        System.out.println("Clicked on Experience box");

        // Step 5: Select tools known
        WebElement javaCheckbox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Java']")));
        javaCheckbox.click();
        WebElement seleniumCheckbox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Selenium']")));
        seleniumCheckbox.click();
        WebElement testngCheckbox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='TestNG']")));
        testngCheckbox.click();
        System.out.println("Chose any of the Tools you are experienced in");

        // Step 6: Select title
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']")));
        dropdown.click();
        Thread.sleep(500);
        WebElement msOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[text()='Ms']")));
        msOption.click();
        System.out.println("Chose how to be addressed option");

        // Step 7: Enter date and time
        WebElement dateContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.o7cIKf")));
        WebElement dateInput = dateContainer.findElement(By.tagName("input"));
        LocalDate dateMinus7 = LocalDate.now().minusDays(7);
        String formattedDate = String.format("%02d-%02d-%d", dateMinus7.getDayOfMonth(), dateMinus7.getMonthValue(), dateMinus7.getYear());
        dateInput.clear();
        dateInput.sendKeys(formattedDate);

        WebElement timeContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.ocBCTb")));
        List<WebElement> timeInputs = timeContainer.findElements(By.tagName("input"));
        timeInputs.get(0).sendKeys("7");
        timeInputs.get(1).sendKeys("30");
        System.out.println("Entered correct time into time input");

        // Step 8: Submit form
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Submit')]")));
        submitButton.click();

        // Step 9: Verify confirmation text
        WebElement confirmationText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'response') or contains(text(),'Thanks for your response, Automation Wizard!')]")));
        String actualText = confirmationText.getText();
        Assert.assertTrue(actualText.contains("Thanks for your response, Automation Wizard!"), "Form submission failed");
        System.out.println("Read the text at the end of submission");
    }
}
