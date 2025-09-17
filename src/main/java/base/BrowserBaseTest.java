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
import utils.BrowserUtils;
import utils.ScreenshotUtils;

public class BrowserBaseTest {
	
	public AppiumDriverLocalService appiumServiceBuilder;
	protected BrowserUtils browserUtils; 
	 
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
    public void setUp()
	{
		BrowserDriverManager.initDriver();
		browserUtils = new BrowserUtils(BrowserDriverManager.getDriver(), 50, 2000);
	}

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        AppiumDriver driver = BrowserDriverManager.getDriver();
        if (driver != null && result.getStatus() == ITestResult.FAILURE) {
            ScreenshotUtils.takeAndSave(driver, "failure_" + result.getName());
        }
        BrowserDriverManager.quitDriver();
    }
    
    @AfterSuite
    public void stopAppiumServer()
    {
    	if (appiumServiceBuilder != null) {
            appiumServiceBuilder.stop();
        }
    }
}
