package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testdata.FeedbackTestData;

public class FeedbackCategoryPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Random random = new Random();

    private By categoryButtons = By.xpath("//div[contains(@class,'overflow-y-auto')]//button");
    private By feedbackBox = By.xpath("//textarea[@placeholder='Write your Twocents here...']");

    private String selectedCategory;

public FeedbackCategoryPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

public String selectRandomCategory() {
    wait.until(d -> d.findElements(categoryButtons).size() > 0);
    List<WebElement> items = driver.findElements(categoryButtons);

    List<WebElement> validItems = new ArrayList<>();
    for (WebElement e : items) {
        String text = e.getText().trim();
            if (!text.isEmpty()
                    && !text.equalsIgnoreCase("Next")
                    && !text.toLowerCase().contains("of")
                    && e.isDisplayed()
                    && e.isEnabled()) {
                validItems.add(e);
               }
            }

    System.out.println("Total Categories: " + validItems.size());

    for (WebElement item : validItems) {
        System.out.println("Category: " + item.getText().trim());
    }

    if (validItems.isEmpty()) {
     throw new RuntimeException("No valid categories found");

        }

    WebElement selected =validItems.get(random.nextInt(validItems.size()));
    selectedCategory = selected.getText();
    System.out.println("Selected Category: " + selectedCategory);
     selected.click();
    return selectedCategory;
    }

public void enterFeedback() {
    String valid = FeedbackTestData.getRandomValidFeedback();
    String invalid = FeedbackTestData.getRandomInvalidFeedback();
    String feedbackText = " - " + valid + "\n" + " - " + invalid;

    WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(feedbackBox) );
      box.clear();
      box.sendKeys(feedbackText);
      System.out.println("Feedback Entered:");
      System.out.println(feedbackText);
    }
}
