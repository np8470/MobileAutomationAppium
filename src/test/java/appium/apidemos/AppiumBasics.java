package appium.apidemos;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumBasics {

	@Test
	public void appiumTest() throws MalformedURLException
	{
		
		// Start Appium Server
		AppiumDriverLocalService appiumServiceBuilder = new AppiumServiceBuilder()
				.withAppiumJS(new File("C:\\Users\\niraj\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1")
				.usingPort(4723)
				.build();
		appiumServiceBuilder.start();
		
		// C:\Users\niraj\AppData\Roaming\npm\node_modules\appium\build\lib\main.js
		
		
		// Set desired capabilities using UiAutomator2Options (Appium 3.x way)
		UiAutomator2Options options = new UiAutomator2Options();
		options.setPlatformName("Android");
		options.setDeviceName("emulator-5554"); // adb devices → to confirm
		options.setApp("D:\\Niraj\\Work\\Eclipse\\Workspace\\automation\\MobileAutomation\\src\\test\\java\\resources\\app-debug.apk"); // Path to your APK
		options.setAutomationName("UiAutomator2"); // Explicitly specify driver
		
		 
		/*
		 * [Appium] Appium REST http interface listener started on http://0.0.0.0:4723
		 * [Appium] You can provide the following URLs in your client code to connect to
		 * this server: http://192.168.29.100:4723/ http://127.0.0.1:4723/ (only
		 * accessible from the same host)
		 */
		
		// Appium 3.x server URL (default)
		
		URL appiumServer = new URL("http://127.0.0.1:4723");
		// If fails, try: new URL("http://127.0.0.1:4723/wd/hub");
		
		
		// create AndroiDriver session
		AndroidDriver androidDriver = new AndroidDriver(appiumServer, options);
		
		 System.out.println("Session started with ID: " + androidDriver.getSessionId());

	        // Example: get device time
	     System.out.println("Device time: " + androidDriver.getDeviceTime());

	     androidDriver.quit();
		
	}
	
}
