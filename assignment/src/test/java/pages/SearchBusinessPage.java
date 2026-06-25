package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import testdata.SearchTestData;

public class SearchBusinessPage {

    WebDriver driver;
    WebDriverWait wait;   

    By searchBox = By.id("search");
    By thirdElement = By.xpath("(//div[contains(@class,'bg-grey') and .//h2])[3]");
    By loginbtn =By.xpath("//a[contains(@href,'/login') and contains(.,'Login')]");
    By popup=By.xpath("//button[contains(text(),'Got it!')]");
    By firstsuggestion = By.xpath("(//button[@role='option'])[1]");

public SearchBusinessPage(WebDriver driver) {
      this.driver = driver;
      this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }
    
public String searchRandomAndSelectThird() {

    String input = SearchTestData.getRandomInput();
    System.out.println("Searching: " + input);
    WebElement search = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
    search.clear();
    search.sendKeys(input);
    search.sendKeys(Keys.ENTER);

    By results = By.xpath("//div[contains(@class,'bg-grey') and .//h2]");
    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(results, 2));

    List<WebElement> items = driver.findElements(results);
    WebElement third = items.get(2);
    String selected = third.getText();
    third.click();
    return selected;

}

public void clickLoginBtn(){
    WebElement login = wait.until(ExpectedConditions.elementToBeClickable(loginbtn));
    login.click();
}

public void handlePopup() {

    try {

        WebElement handlepopup = wait.until(ExpectedConditions.elementToBeClickable(popup));
        if (handlepopup.isDisplayed()) {
        handlepopup.click();
        System.out.println("Popup displayed and clicked");

        }

    } catch (TimeoutException e) {
    System.out.println("Popup not displayed, continuing next step");

    }

}

public void  searchAndClickFirst(String input) {
    WebElement search = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
    search.clear();
    search.sendKeys(input);

WebElement first = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(firstsuggestion)).get(0);
((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", first );

try {

    Thread.sleep(300);

    } catch (InterruptedException ignored) {}

    ((JavascriptExecutor) driver).executeScript(

    "arguments[0].click();", first

    );

}
}