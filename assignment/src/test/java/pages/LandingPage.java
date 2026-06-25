package pages;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ScrollUtils;

public class LandingPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private ScrollUtils scroll;

    private By showMoreBtn = By.xpath("//button[contains(text(),'Show More')]");
    private By businessCards = By.xpath("//a[contains(@href,'/business') and .//*[contains(text(),'Twocents')]]");  

    public LandingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.scroll = new ScrollUtils(driver);
    }
    
    public List<WebElement> getBusinessList() {
      return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(businessCards));
    }
    public void clickShowMoreOnce() {
       WebElement showMore = wait.until(ExpectedConditions.visibilityOfElementLocated(showMoreBtn));
       scroll.scrollToElement(showMore);
       wait.until(ExpectedConditions.elementToBeClickable(showMore));
    try {
      Thread.sleep(5000);
      showMore.click();

    } catch (Exception e) {
       JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", showMore);
    }
}
    public void clickRandomBusiness() {

     int oldSize = driver.findElements(businessCards).size();
     clickShowMoreOnce();
     wait.until(driver -> driver.findElements(businessCards).size() > oldSize);

    List<WebElement> businesses = getBusinessList();

    if (businesses.isEmpty()) {
         throw new RuntimeException("No businesses found on landing page");
        }

    System.out.println("Total businesses found: " + businesses.size());
    for (WebElement b : businesses) {
        System.out.println(b.getText());

    }
    int index = new Random().nextInt(businesses.size());
    WebElement selectedBusiness = businesses.get(index);

    System.out.println("Selected Random Business:");
    System.out.println(selectedBusiness.getText());

    ((JavascriptExecutor) driver).executeScript( "arguments[0].scrollIntoView({block: 'center'});",
     selectedBusiness );
     wait.until(ExpectedConditions.elementToBeClickable(selectedBusiness));

      try {
        selectedBusiness.click();
     } catch (Exception e) {  
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectedBusiness);
     }

    wait.until(ExpectedConditions.urlContains("business"));

}
}


   

    

