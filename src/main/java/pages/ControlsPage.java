package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.AndroidUtils;

public class ControlsPage {

	private AppiumDriver driver;

    public ControlsPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @FindBy(xpath = "//android.widget.TextView[@text='2. Dark Theme']")
    private WebElement darkThemeOption;

    @FindBy(id = "io.appium.android.apis:id/edit")
    private WebElement editText;
    
    AndroidUtils androidUtils = new AndroidUtils(driver, 60);

    public void openDarkThemeControls() {
        //darkThemeOption.click();
    	androidUtils.clickElement(darkThemeOption);
    }

    public void enterText(String text) {
        //editText.sendKeys(text);
        androidUtils.setText(darkThemeOption, text);
    }
	
}
