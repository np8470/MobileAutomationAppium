package utils;

import base.DriverManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class KeyboardEventUtils {

	public static AppiumDriver driver = DriverManager.getDriver();
	
	 public static void keyboardEvent()
	    {
	    	((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.HOME));
	    	((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.BACK));
	    	((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.ENTER));
	    }
	
}
