package pages.apidemos;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class MainPage {

	private AppiumDriver driver;

    public MainPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    //@FindBy(xpath = "//android.widget.TextView[@text='Views']")
    @FindBy(xpath = "//android.widget.TextView[@content-desc=\"Views\"]")
    private WebElement viewsMenu;
    
    @AndroidFindBy(accessibility = "Preference")
    private WebElement preferenceMenu;

    public ViewsPage openViews() {
        viewsMenu.click();
        return new ViewsPage(driver);
    }
	
    public PreferencePage openPreference() {
		preferenceMenu.click();
		return new PreferencePage(driver);
	}
}
