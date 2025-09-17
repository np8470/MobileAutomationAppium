package pages.generalstore;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class SplashPage {
	
	private AppiumDriver driver;
	
	public SplashPage(AppiumDriver driver) {
		this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.ViewGroup\")")
    private WebElement splashScreen;
	
	public GeneralStoreFormPage clickOnSplashScreen()
	{
		splashScreen.click();
		return new GeneralStoreFormPage(driver);
	}

}
