package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testdata.FeedbackTestData;

public class ReviewFeedbackPage {
  
private WebDriver driver;
private WebDriverWait wait;

public ReviewFeedbackPage(WebDriver driver)
 {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

 }
    private By editButton = By.xpath("(//h3[contains(text(),'My Twocents is...')]//following::button)[1]");
    private By feedBackText = By.id("editMessage");
    private By saveButton = By.xpath("//button[contains(text(),'Save')]");
    private By anonymousRadio = By.xpath(
    "(//div[@class='flex items-center justify-start gap-2.5']//child::img//following-sibling::span//following::input)[1]");
    private By submitButton =By.xpath("//button[contains(text(),'Submit')]");

public void clickEdit() {
    wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
    System.out.println("Clicked Edit");
 }


public void editFeedback() {
    
    WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(feedBackText));
    box.click();
    ((JavascriptExecutor) driver).executeScript("arguments[0].value='';", box);
    ((JavascriptExecutor) driver).executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", box);
     wait.until(driver ->driver.findElement(feedBackText).getAttribute("value").isEmpty());

    String newFeedback =FeedbackTestData.getRandomValidFeedback()+ "\n"+ FeedbackTestData.getRandomInvalidFeedback();
    box.sendKeys(newFeedback);

    WebElement saveBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(saveButton));
    wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBtn);
    wait.until(ExpectedConditions.stalenessOf(saveBtn));

    WebElement updatedBox = wait.until(ExpectedConditions.visibilityOfElementLocated(feedBackText));
    System.out.println("Feedback updated after edit:");
    System.out.println(updatedBox.getAttribute("value"));

}
public void selectAnonymous(boolean anonymous) {
     if (anonymous) {
      wait.until(ExpectedConditions.elementToBeClickable(anonymousRadio)).click();
      System.out.println("Selected: Anonymous");

        } else {
      wait.until(ExpectedConditions.elementToBeClickable(anonymousRadio)).click();
      System.out.println("Selected: Show Name");

        }
    }
public void sumbitButton(){
      wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();

}
}

    

