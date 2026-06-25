package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExperienceRatingPage {
    
    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    private By emojis = By.xpath("//div[@aria-label='Emoji rating options']//button[@aria-label]");



public ExperienceRatingPage(WebDriver driver) {
       this.driver = driver;
       this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       this.actions = new Actions(driver);

 }

public void dragAndCaptureFlow() {
  List<WebElement> emojiList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(emojis));
  System.out.println("Total emojis: " + emojiList.size());

  Actions actions = new Actions(driver);
    for (int i = 0; i < emojiList.size(); i++) {
    emojiList = driver.findElements(emojis);
    WebElement targetEmoji = emojiList.get(i);
    actions.moveToElement(targetEmoji).pause(Duration.ofMillis(200)).click().perform();
    sleep(1000); 
    String selected = getActiveEmoji();
    System.out.println("Step " + (i + 1) + " => " + selected);

    }

}

public void printAndSelectRandom() {
    
    List<WebElement> elements =wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(emojis));
    List<String> labels = new ArrayList<>();

    for (WebElement e : elements) {
        labels.add(e.getAttribute("aria-label"));

    }
    System.out.println("Total emojis: " + labels.size());
    
    for (String l : labels) {
    System.out.println(l);

    }
    int randomIndex = new Random().nextInt(labels.size());
    String targetLabel = labels.get(randomIndex);
    System.out.println("RatingExperience: " + targetLabel);

    List<WebElement> freshElements =driver.findElements(emojis);

    for (WebElement e : freshElements) {
    String label = e.getAttribute("aria-label");
    if (label.equals(targetLabel)) {
       ((JavascriptExecutor) driver).executeScript("arguments[0].click();", e);
    break;
    }

    }
    sleep(500);
}
    private String getActiveEmoji() {
        List<WebElement> selected =driver.findElements(By.xpath("//button[@aria-label and @aria-pressed='true']"));

     if (!selected.isEmpty()) {
       return selected.get(0).getAttribute("aria-label");
     }
     return "NONE";
    }

    private void sleep(long ms) {
     try {
      Thread.sleep(ms);
    } catch (InterruptedException e) {
       e.printStackTrace();

        }

    }
     

}