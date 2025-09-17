package appium.apidemos;

import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.ScreenOrientation;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverManager;
import pages.MainPage;
import pages.PreferencePage;
import utils.AndroidUtils;

public class WiFiSettingsTest extends BaseTest{
	
	
	@Test
	public void testWiFiSettings() {
		
		MainPage main = new MainPage(DriverManager.getDriver());
		PreferencePage preferencePage = main.openPreference();
		preferencePage.clickPreferenceDependencies();
		preferencePage.clickWiFiCheckbox();
		
		//preferencePage.rotateLandscapeMode(ScreenOrientation.LANDSCAPE);
		preferencePage.rotateLandscapeMode();
		
		preferencePage.clickWiFiSettings();
		Assert.assertEquals(preferencePage.getWiFiSettingsTitle(), "WiFi settings");
		
		
		
		preferencePage.enterWiFiName("Niraj");
		preferencePage.clickOkButton();
	}
	

}
