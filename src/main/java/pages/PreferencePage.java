package pages;

import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.AndroidUtils;
import utils.GestureUtils;



public class PreferencePage {
	private AppiumDriver driver;

    public PreferencePage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(accessibility = "3. Preference dependencies")
    private WebElement preferenceDependencies;
    
    @AndroidFindBy(id = "android:id/checkbox")
    private WebElement wiFiCheckbox;
    
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"WiFi settings\")")
    private WebElement wiFISettings;
    
    @AndroidFindBy(id = "android:id/alertTitle")
    private WebElement wiFiSettingsTitle;
    
    @AndroidFindBy(id = "android:id/edit")    
    private WebElement enterWiFiName;
    
    @AndroidFindBy(id = "android:id/button1")
    private WebElement okButton;

    AndroidUtils androidUtils = new AndroidUtils(driver, 60);
    
    public void openPreference() {
    	androidUtils.clickElement(preferenceDependencies);
    	//preferenceDependencies.click();
	}
    
    public void clickPreferenceDependencies()
    {
    	androidUtils.clickElement(preferenceDependencies);
    	//preferenceDependencies.click();
    }
    
    public void clickWiFiCheckbox() {
    	androidUtils.clickElement(wiFiCheckbox);
    	//wiFiCheckbox.click();
	}
    
    public void clickWiFiSettings() {
    	androidUtils.clickElement(wiFISettings);
    	//wiFISettings.click();
	}
    
    public String getWiFiSettingsTitle()
    {
    	return androidUtils.getText(wiFiSettingsTitle);
    	//return wiFiSettingsTitle.getText();
    }
    
    public void enterWiFiName(String wifi)
    {
    	androidUtils.setText(enterWiFiName, wifi);
    	//enterWiFiName.sendKeys(wifi);
    }
    
    public void clickOkButton()
    {
    	androidUtils.clickElement(okButton);
    	//okButton.click();
    }
    
    public void rotateLandscapeMode()
    {
    	//GestureUtils.changeOrientation(orientation);
    	//((AndroidDriver) driver).rotate(orientation);
    	androidUtils.rotateLandscape();
    }
   
}
