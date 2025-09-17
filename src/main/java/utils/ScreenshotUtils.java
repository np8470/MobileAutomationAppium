package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Base64;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


import io.appium.java_client.AppiumDriver;

public class ScreenshotUtils {

	
	public static File takeAndSave(AppiumDriver driver, String namePrefix) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dir = new File("reports/screenshots");
        dir.mkdirs();
        File dest = new File(dir, namePrefix + "_" + System.currentTimeMillis() + ".png");
        try {
            FileUtils.copyFile(src, dest);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save screenshot", e);
        }
        return dest;
    }

    public static String readAsBase64(File f) {
        try {
            return Base64.getEncoder().encodeToString(Files.readAllBytes(f.toPath()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
	
}
