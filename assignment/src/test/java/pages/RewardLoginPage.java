package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ConfigReader;

public class RewardLoginPage {
    WebDriver driver;
    WebDriverWait wait;

  public RewardLoginPage(WebDriver driver) {
      this.driver = driver;
      this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      ConfigReader.loadProperties();

    }
   By countryCode = By.xpath("//button[@role='combobox']");
   By mobileField = By.xpath("//select[@name='countryCode']//following-sibling::input");
   By continueBtn = By.xpath("//span[contains(text(),'Continue')]//parent::button");
   By errorMsg = By.xpath("//span[contains(text(),'Mobile number ')]");
   By otpField = By.xpath("//input[@class='disabled:cursor-not-allowed w-full']");
   By continueBtn2 = By.xpath("//button[contains(text(),'Continue')]");
   By streakWeeks = By.xpath("//*[starts-with(text(),'Wk')]");
   By streakMessage = By.xpath("//div[@class='flex flex-col items-center gap-2 text-center text-black']");
   By rewardPoints = By.xpath("//div[@class='flex items-baseline']//span");
 
public void selectCountryCode(String code) throws Exception {
     
    Thread.sleep(5000);
    WebElement dropdown = wait.until( ExpectedConditions.elementToBeClickable(countryCode));
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);
    Thread.sleep(5000);

    By option = By.xpath("//div[@role='option']//span[contains(text(),'" + code + "')]");
    WebElement value = wait.until(ExpectedConditions.visibilityOfElementLocated(option));
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", value);

    }
public void enterInvalidMobile() {
    WebElement mobile = wait.until(ExpectedConditions.visibilityOfElementLocated(mobileField));
    mobile.sendKeys(ConfigReader.getValue("invalidMobile"));

    }
public void enterValidMobile() {
    WebElement mobile = wait.until(ExpectedConditions.visibilityOfElementLocated(mobileField));
    mobile.click();
    mobile.clear();
    mobile.sendKeys(ConfigReader.getValue("validMobile"));

    }

public void clickContinue() {
    wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();

    }


public String getErrorMessage() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg)).getText();

    }

public void enterMasterOTP() {
    wait.until(ExpectedConditions.visibilityOfElementLocated(otpField)).sendKeys(ConfigReader.getValue("masterOtp"));

    }
public void clickOtpContinue() throws InterruptedException {
    Thread.sleep(3000);
wait.until(ExpectedConditions.elementToBeClickable(continueBtn2)).click();
}

public boolean isBoomDisplayed() {
    try {
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
      By boom = By.xpath("//h3[contains(text(),'Boom')]");
      WebElement boomElement = wait.until(ExpectedConditions.visibilityOfElementLocated(boom));
      return boomElement.isDisplayed();

    } catch (Exception e) {
      return false;
    }

}

public String getRewardPoints() {
    try {
     WebElement points = wait.until(ExpectedConditions.visibilityOfElementLocated(rewardPoints));
     return points.getText().replaceAll("\\D", "");

    } catch (Exception e) {
      return "0";

    }

}
public String getRewardText() {
   try {
   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
   WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'mt-8')]")));
   return msg.getText();

    } catch (Exception e) {
      return "Reward message not found";

    }

}

public void clickRewardContinue() {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
    "//a[contains(@href,'post-suggestion')]")));
    btn.click();
}

public boolean isStreakPageDisplayed() {
    try {
    wait.until(ExpectedConditions.visibilityOfElementLocated(streakMessage));
    return true;
    } catch (TimeoutException e) {
    return false;

    }

}

public String getStreakText(){
    return wait.until(ExpectedConditions.visibilityOfElementLocated(streakMessage)).getText();

}

public String getHighlightedWeek(){
    return wait.until(ExpectedConditions.visibilityOfElementLocated(streakWeeks)).getText();

}

}