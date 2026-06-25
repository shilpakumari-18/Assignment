package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReadUnreadFeedbackPage {

    WebDriverWait wait;
    WebDriver driver;

public ReadUnreadFeedbackPage(WebDriver driver) {
    this.driver = driver;
}

    By feedbackIcon = By.xpath("//a[@href='/user/account/feedback']");
    By unreadFeedbacks = By.xpath(
    "//div[contains(@class,'flex w-full flex-col gap-3')]//article[.//span[contains(@class,'bg-blue')]]");
    By readFeedbacks = By.xpath(
    "//div[contains(@class,'flex w-full flex-col gap-3')]//article[not(.//span[contains(@class,'bg-blue')]");

 public void clickFeedbackbtn() {
   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
   WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(feedbackIcon));
   wait.until(ExpectedConditions.elementToBeClickable(btn));

    try {

        btn.click();

    } catch (Exception e) {

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

    }

}

public void unReadFeedbacks(){
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    List<WebElement> feedbackList = wait.until(
        ExpectedConditions.visibilityOfAllElementsLocatedBy(unreadFeedbacks)
    );
    System.out.println("========== Unread ==========");

    for (WebElement feedback : feedbackList) {
        System.out.println(feedback.getText());
        System.out.println("------------------------------");
    }
    System.out.println("Total Feedbacks : " + feedbackList.size());
}

public void readFeedbacks(){
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    List<WebElement> feedbackList = wait.until(
        ExpectedConditions.visibilityOfAllElementsLocatedBy(unreadFeedbacks)
    );

    System.out.println("========== Read ==========");
    for (WebElement feedback : feedbackList) {
        System.out.println(feedback.getText());
        System.out.println("------------------------------");
    }
    System.out.println("Total Feedbacks : " + feedbackList.size());
}


}
