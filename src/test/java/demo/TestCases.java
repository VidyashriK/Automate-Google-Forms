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
        // Initialize Chrome browser
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        System.out.println("Browser started");
    }

    @AfterTest
    public void endTest() {
        // Close the browser
        driver.quit();
    }

    @Test
    public void testCase01() throws InterruptedException {
        // Open the Google Form URL
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        System.out.println("Google Form opened successfully");

        WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.whsOnd.zHQkBf")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nameField);
        nameField.sendKeys("Crio Learner");
        System.out.println("Name entered successfully");

        long epoch = System.currentTimeMillis();
        WebElement reasonBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea")));
        reasonBox.sendKeys("I want to be the best QA Engineer! " + epoch);
        System.out.println("Reason entered successfully");

        WebElement expBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(.,'0 - 2')]")));
        expBox.click();
        System.out.println("Experience level selected successfully");

        WebElement javaBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Java']")));
        javaBox.click();
        WebElement seleniumBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Selenium']")));
        seleniumBox.click();
        WebElement testngBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='TestNG']")));
        testngBox.click();
        System.out.println("Skills selected successfully");

        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']")));
        dropdown.click();
        Thread.sleep(500);
        WebElement msOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[text()='Ms']")));
        msOption.click();
        System.out.println("Title selected successfully");

        WebElement dateField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.o7cIKf input")));
        LocalDate dateMinus7 = LocalDate.now().minusDays(7);
        String formattedDate = String.format("%02d-%02d-%d", dateMinus7.getDayOfMonth(), dateMinus7.getMonthValue(), dateMinus7.getYear());
        dateField.clear();
        dateField.sendKeys(formattedDate);
        System.out.println("Date entered successfully");

        WebElement timeContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.ocBCTb")));
        List<WebElement> timeInputs = timeContainer.findElements(By.tagName("input"));
        timeInputs.get(0).sendKeys("7");
        timeInputs.get(1).sendKeys("30");
        System.out.println("Time entered successfully");

        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Submit')]")));
        submitButton.click();
        System.out.println("Form submitted successfully");

        WebElement confirmationText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'Thanks for your response, Automation Wizard!')]")));
        String actualText = confirmationText.getText();
        Assert.assertTrue(actualText.contains("Thanks for your response, Automation Wizard!"), "Form submission failed");
    }
}
