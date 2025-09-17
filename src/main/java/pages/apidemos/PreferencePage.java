package pages.apidemos;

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

    public void openPreference() {
    	preferenceDependencies.click();
	}
    
    public void clickPreferenceDependencies()
    {
    	preferenceDependencies.click();
    }
    
    public void clickWiFiCheckbox() {
    	wiFiCheckbox.click();
	}
    
    public void clickWiFiSettings() {
    	wiFISettings.click();
	}
    
    public String getWiFiSettingsTitle()
    {
    	return wiFiSettingsTitle.getText();
    }
    
    public void enterWiFiName(String wifi)
    {
    	enterWiFiName.sendKeys(wifi);
    }
    
    public void clickOkButton()
    {
    	okButton.click();
    }
    
    public void rotateMode(ScreenOrientation orientation)
    {
    	//GestureUtils.changeOrientation(orientation);
    	((AndroidDriver) driver).rotate(orientation);
    }
    
    public void keyboardEvent()
    {
    	((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.HOME));
    	((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.BACK));
    	((AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.ENTER));
    }
   
}
