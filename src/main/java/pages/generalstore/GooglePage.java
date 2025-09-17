package pages.generalstore;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.AndroidUtils;

public class GooglePage {
	
	private AppiumDriver driver;
	
	public GooglePage(AppiumDriver driver) {
		this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@FindBy(name = "q")
	private WebElement searchBox;
	
	AndroidUtils androidUtils = new AndroidUtils(driver, 60);
	
	public void searchGoogle(String searchValue)
	{
		androidUtils.setText(searchBox, searchValue);
		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
		((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));

	}
	
	
	
	

	
}
