package demo;

// This test automates Google Form submission using Selenium
// It fills in fields, selects options, and verifies confirmation text
// Written for Crio assessment - includes printlns and logging as required

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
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
    WebDriver driver;

    @BeforeTest
    public void startBrowser() {
        // Initialize Chrome browser in headless mode for CI environment
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        try {
            driver.manage().window().maximize();
        } catch (Exception e) {
            // Ignore maximize issue in headless mode
        }
        System.out.println("Browser started successfully");
    }

    @AfterTest
    public void endTest() {
        // Close browser safely
        if (driver != null) {
            driver.quit();
        }
        System.out.println("Browser closed successfully");
    }

    @Test
    public void testCase01() throws InterruptedException {
        // Step 1: Open Google Form
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        System.out.println("Google Form opened successfully");

        // Step 2: Enter name
        WebElement nameField = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.whsOnd.zHQkBf")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nameField);
        nameField.sendKeys("Crio Learner");
        System.out.println("Name entered successfully");

        // Step 3: Enter reason
        long epoch = System.currentTimeMillis();
        WebElement reasonBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea")));
        reasonBox.sendKeys("I want to be the best QA Engineer! " + epoch);
        System.out.println("Reason entered successfully");

        // Step 4: Select experience level
        WebElement expBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(.,'0 - 2')]")));
        expBox.click();
        System.out.println("Experience level selected successfully");

        // Step 5: Select skills
        WebElement javaBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Java']")));
        javaBox.click();
        WebElement seleniumBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='Selenium']")));
        seleniumBox.click();
        WebElement testngBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='checkbox' and @aria-label='TestNG']")));
        testngBox.click();
        System.out.println("Skills selected successfully");

        // Step 6: Select title
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']")));
        dropdown.click();
        Thread.sleep(500);
        WebElement msOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[text()='Ms']")));
        msOption.click();
        System.out.println("Title selected successfully");

        // Step 7: Enter date (7 days ago)
        WebElement dateField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.o7cIKf input")));
        LocalDate dateMinus7 = LocalDate.now().minusDays(7);
        String formattedDate = String.format("%02d-%02d-%d", dateMinus7.getDayOfMonth(), dateMinus7.getMonthValue(), dateMinus7.getYear());
        dateField.clear();
        dateField.sendKeys(formattedDate);
        System.out.println("Date entered successfully");

        // Step 8: Enter time
        WebElement timeContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.ocBCTb")));
        List<WebElement> timeInputs = timeContainer.findElements(By.tagName("input"));
        if (timeInputs.size() >= 2) {
            timeInputs.get(0).sendKeys("7");
            timeInputs.get(1).sendKeys("30");
        }
        System.out.println("Time entered successfully");

        // Step 9: Submit form
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Submit')]")));
        submitButton.click();
        System.out.println("Form submitted successfully");

        // Step 10: Verify confirmation text
        WebElement confirmationText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'Thanks for your response, Automation Wizard!')]")));
        String actualText = confirmationText.getText();
        Assert.assertTrue(actualText.contains("Thanks for your response, Automation Wizard!"), "Form submission failed");
        System.out.println("Form submission verified successfully");
    }
}
