package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
// import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Wrappers {
    public ChromeDriver driver;

    public void click(WebElement element) {
        try {
            element.click();
        } catch (Exception e) {
        }
    }

    public void sendKeys(WebElement element, String text) {
        try {
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
        }
    }

    public String getText(WebElement element) {
        try {
            return element.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public void handleAlert(boolean accept) {
        try {
            Alert alert = driver.switchTo().alert();
            if (accept) {
                alert.accept();
            } else {
                alert.dismiss();
            }
        } catch (Exception e) {
        }
    }

    public long getCurrentEpoch() {
        return Instant.now().getEpochSecond();
    }

    public String getCurrentDateTime(String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return LocalDateTime.now().format(formatter);
    }
}
