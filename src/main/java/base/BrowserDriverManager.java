package base;

import java.io.File;
import java.net.URL;
import java.time.Duration;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utils.ConfigReader;

public class BrowserDriverManager {

	private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    public static AppiumDriver getDriver() { return DRIVER.get(); }

    public static void initDriver() {
        try {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName(ConfigReader.get("platformName"));
            options.setAutomationName(ConfigReader.get("automationName"));
            options.setDeviceName(ConfigReader.get("deviceName"));
            options.setCapability("browserName", "Chrome");
            String apk = ConfigReader.get("app");
            String pkg = ConfigReader.get("appPackage");
            String act = ConfigReader.get("appActivity");
            if (apk != null && !apk.isBlank() && new File(apk).exists()) {
                options.setApp(new File(apk).getAbsolutePath());
            } else if (pkg != null && act != null && !pkg.isBlank() && !act.isBlank()) {
                options.setAppPackage(pkg);
                options.setAppActivity(act);
            } else {
                throw new IllegalStateException("Provide either 'app' APK path or both 'appPackage' and 'appActivity' in config.properties");
            }

            options.setAutoGrantPermissions(true);
            options.setNoReset(false);
            options.setNewCommandTimeout(Duration.ofSeconds(180));
            options.setCapability("appium:chromedriverAutodownload", true);
            String server = ConfigReader.get("appiumServerURL");
            AndroidDriver driver = new AndroidDriver(new URL(server), options);
            DRIVER.set(driver);
            int implicit = ConfigReader.getInt("implicitWait", 5);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicit));
        } catch (Exception e) {
            throw new RuntimeException("Driver init failed: " + e.getMessage(), e);
        }
    }

    public static void quitDriver() {
        AppiumDriver d = DRIVER.get();
        if (d != null) {
            d.quit();
            DRIVER.remove();
        }
    }
	
}
