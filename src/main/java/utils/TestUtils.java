package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.appium.java_client.AppiumDriver;

public class TestUtils {

	public static String timestamp() {
        return new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    }

    public static String takeScreenshot(AppiumDriver driver, String screenshotsDir, String namePrefix) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String path = screenshotsDir + "/" + namePrefix + "_" + timestamp() + ".png";
        try {
            FileUtils.copyFile(src, new File(path));
        } catch (IOException e) {
            throw new RuntimeException("Failed to save screenshot: " + path, e);
        }
        return path;
    }
	
}
