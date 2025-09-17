package base;



import java.io.File;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import utils.ScreenshotUtils;

public class BaseTest {
	
	public AppiumDriverLocalService appiumServiceBuilder;
	
	@BeforeSuite
	public void startAppiumServer()
	{
		appiumServiceBuilder = new AppiumServiceBuilder()
				.withAppiumJS(new File("C:\\Users\\niraj\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1")
				.usingPort(4723)
				.withArgument(() -> "--allow-insecure", "uiautomator2:chromedriver_autodownload") // Allow insecure flag for chromedriver_autodownload (Hybrid app - web view)
				.build();
		appiumServiceBuilder.start();
	}
	
	@BeforeMethod(alwaysRun = true)
    public void setUp() { DriverManager.initDriver(); }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        AppiumDriver driver = DriverManager.getDriver();
        if (driver != null && result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtils.takeAndSave(driver, "failure_" + result.getName());
        }
        DriverManager.quitDriver();
    }
    
    @AfterSuite
    public void stopAppiumServer()
    {
    	appiumServiceBuilder.stop();
    }
}
