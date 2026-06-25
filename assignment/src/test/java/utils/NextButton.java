package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NextButton {

    private WebDriver driver;
    private WebDriverWait wait;

    private By nextButton = By.xpath("//span[text()='Next']//ancestor::button");

public NextButton(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

}
public void clickNext() {
    WebElement next = wait.until(ExpectedConditions.elementToBeClickable(nextButton));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", next);
    try {
      next.click();

} catch (Exception e) {
   ((JavascriptExecutor) driver).executeScript("arguments[0].click();", next);

}
   System.out.println("Clicked Next");
}

}
    

