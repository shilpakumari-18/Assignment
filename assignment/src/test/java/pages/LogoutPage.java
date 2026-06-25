package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class LogoutPage {

    WebDriver driver;

    public LogoutPage(WebDriver driver) {
    this.driver = driver;

    }

    By profileBtn = By.xpath("//span[contains(text(),'Open rewards menu')]/parent::button");
    By logoutBtn = By.xpath("//a[@href='/logout?token=expired']");


    public void profileIcon(){
    WebElement profile = new WebDriverWait(driver, Duration.ofSeconds(15))
    .until(ExpectedConditions.elementToBeClickable(profileBtn));
    profile.click();
    }
    
    public void logout() throws InterruptedException {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(logoutBtn));
    wait.until(ExpectedConditions.elementToBeClickable(btn));

    try {

      btn.click();

    } catch (Exception e) {

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

    }

}
}

    

