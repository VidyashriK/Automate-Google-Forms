package demo;

// This test automates Google Form submission using Selenium
// It fills in fields, selects options, and verifies confirmation text
// Written for Crio assessment - requires at least 3 comments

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

public class TestCases {
    ChromeDriver driver;

    @BeforeTest
    public void startBrowser() {
        // Initialize Chrome browser with required options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        // Close the browser after all tests
        driver.quit();
    }

    @Test
    public void testCase01() throws InterruptedException {
        // Create wait instance for explicit waits
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 1: Open the Google Form URL
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        // Step 2: Fill out text fields (name and reason)
        WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.whsOnd.zHQkBf")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nameField);
        nameField.sendKeys("Crio Learner");

        long epoch = System.currentTimeMillis();
        WebElement reasonBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea")));
        reasonBox.sendKeys("I want to be the best QA Engineer! " + epoch);

        // Step 3: Select experience and tools checkboxes
        WebElement expBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(.,'0 - 2')]")));
        expBox.click();

        WebElement javaBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Java']")));
        javaBox.click();
        WebElement seleniumBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Selenium']")));
        seleniumBox.click();
        WebElement testngBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='TestNG']")));
        testngBox.click();

        // Step 4: Choose dropdown option for title
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']")));
        dropdown.click();
        Thread.sleep(500);
        WebElement msOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[text()='Ms']")));
        msOption.click();

        // Step 5: Fill in date and time fields
        WebElement dateField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.o7cIKf input")));
        LocalDate dateMinus7 = LocalDate.now().minusDays(7);
        String formattedDate = String.format("%02d-%02d-%d", dateMinus7.getDayOfMonth(), dateMinus7.getMonthValue(), dateMinus7.getYear());
        dateField.clear();
        dateField.sendKeys(formattedDate);

        WebElement timeContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.ocBCTb")));
        List<WebElement> timeInputs = timeContainer.findElements(By.tagName("input"));
        timeInputs.get(0).sendKeys("7");
        timeInputs.get(1).sendKeys("30");

        // Step 6: Submit the form and verify the confirmation message
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Submit')]")));
        submitButton.click();

        WebElement confirmationText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'Thanks for your response, Automation Wizard!')]")));
        String actualText = confirmationText.getText();
        Assert.assertTrue(actualText.contains("Thanks for your response, Automation Wizard!"), "Form submission failed");
    }
}
