package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {
    public static String takeScreenshot(WebDriver driver, String testName) {

    TakesScreenshot ts = (TakesScreenshot) driver;

    File src = ts.getScreenshotAs(OutputType.FILE);

    String path = System.getProperty("user.home")
            + "/Downloads/screenshots/"
            + testName + "_"
            + System.currentTimeMillis()
            + ".png";

    try {
        File folder = new File(System.getProperty("user.home") + "/Downloads/screenshots/");
        if (!folder.exists()) {
            folder.mkdirs();   
        }

        FileUtils.copyFile(src, new File(path));

    } catch (IOException e) {
        e.printStackTrace();
    }

    System.out.println("Screenshot saved at: " + path);

    return path;
}
    
}
