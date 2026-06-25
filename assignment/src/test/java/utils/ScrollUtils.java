package utils;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScrollUtils {

    private WebDriver driver;
    private WebDriverWait wait;

   public ScrollUtils(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

public void scrollToElement(WebElement element) {
        
    try {
         wait.until(ExpectedConditions.visibilityOf(element));
         JavascriptExecutor js = (JavascriptExecutor) driver;
         js.executeScript(
          "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);

        }catch (StaleElementReferenceException e) {
         throw new RuntimeException("Element became stale while scrolling", e);
         }
         }

    }

