package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.ScreenshotUtils;

public class BaseClass {
    
    public WebDriver driver;

    @BeforeMethod

    public void setup()
    {
        driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://staging-fe.mytwocents.io/");
    }
    

    @AfterMethod
    
    public void tearDown(ITestResult result) {
       if (ITestResult.FAILURE == result.getStatus()) {

            String testName = result.getName();

            ScreenshotUtils.takeScreenshot(driver, testName);

        }
       if (driver != null) {
          driver.quit();
         }

    }

}
