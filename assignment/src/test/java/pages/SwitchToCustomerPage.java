package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SwitchToCustomerPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By profilebtn = By.xpath("//button[@aria-label='Click to open account menu.']");
    private By switchuser = By.xpath("//span[contains(text(),'Switch to Customer Experience')]");


public SwitchToCustomerPage(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

public void profileButton(){
    WebElement profile = wait.until(ExpectedConditions.elementToBeClickable(profilebtn));
    profile.click();


}
public void switchCustomerExperience(){
    WebElement switchExperience = wait.until(ExpectedConditions.elementToBeClickable(switchuser));
    switchExperience.click();
}
}
