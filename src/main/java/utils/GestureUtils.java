package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import base.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class GestureUtils {

	public static AppiumDriver driver = DriverManager.getDriver();
	
	public static void longClickGesture(WebElement element)
    {
		//driver = DriverManager.getDriver();
    	((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
    		    "elementId", ((RemoteWebElement) element).getId()
    		));
    }
	
	
	public static WebElement scrollToText(AppiumDriver driver, String visibleText) {
	    return driver.findElement(AppiumBy.androidUIAutomator(
	        "new UiScrollable(new UiSelector().scrollable(true))" +
	        ".scrollIntoView(new UiSelector().text(\"" + visibleText + "\"))"
	    ));
	}

	public static void scrollToEndGestures(String direction)
	{
		boolean canScrollMore;
		do {
			canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
				    "left", 100, "top", 100, "width", 200, "height", 200,
				    "direction", "\"" + direction + "\"",
				    "percent", 3.0
				));
		} while (canScrollMore);
	}
	
	public static void scrollToTextGestures(WebElement element)
	{
		boolean canScrollMore;
		do {
			canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap
					.of("elementId", ((RemoteWebElement) element).getId(), "direction", "down", "percent", 3.0));
		} while (canScrollMore);
	}
	
	public static void swipeGestures(WebElement element, String direction)
	{
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
			    //"left", 100, "top", 100, "width", 200, "height", 200,
				"elementId", ((RemoteWebElement) element).getId(),
			    "direction", direction.toUpperCase(),
			    "percent", 0.75
			));

	}
	
	public static void dragGesture(WebElement element, int endPointX, int endPointY)
	{
		((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement) element).getId(),
			    "endX", endPointX,
			    "endY", endPointY
			));
	}
	
	public static void changeOrientation(String orientation) {
        
            ((JavascriptExecutor) driver).executeScript("mobile: setOrientation",
                    ImmutableMap.of("orientation", orientation.toUpperCase()));
    }

	
}
