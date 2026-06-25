package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BusinessDetailsPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private By businessName = By.xpath("//div[@class='flex flex-col gap-1 pb-[2px] break-words col-span-1']//h2");
    private By businessAddress = By.xpath("//div[@class='flex flex-col gap-1 pb-[2px] break-words col-span-1']//p");
    private By twocentsRewards = By.xpath("//*[contains(text(),'Twocents Rewards')]");
    private By letsDoItBtn = By.xpath("//button[contains(normalize-space(.),'do it')]");

public BusinessDetailsPage(WebDriver driver) {        
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

public String getBusinessName() {
      return wait.until(ExpectedConditions.visibilityOfElementLocated(businessName)).getText();
    }

public String getBusinessAddress() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(businessAddress) ).getText();

    }

public boolean isTwocentsRewardsPresent() {
      return !driver.findElements(twocentsRewards).isEmpty();

    }

public void clickLetsDoIt() {
     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));     
     WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(letsDoItBtn));
     ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
     wait.until(ExpectedConditions.elementToBeClickable(btn));
     btn.click();

}
}




