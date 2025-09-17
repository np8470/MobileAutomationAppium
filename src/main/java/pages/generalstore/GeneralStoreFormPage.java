package pages.generalstore;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.AndroidUtils;
import utils.GestureUtils;

public class GeneralStoreFormPage {
	
	private AppiumDriver driver;
	
	public GeneralStoreFormPage(AppiumDriver driver) {
		this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id = "android:id/text1")
	private WebElement selectCountry;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/nameField")
	private WebElement nameElement;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/radioFemale")
	private WebElement femaleRadioButton;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
	private WebElement letsShopButton;
	
	@AndroidFindBy(xpath = "//android.widget.Toast[1]")
	private WebElement enterNameMsg;
	
	AndroidUtils androidUtils = new AndroidUtils(driver, 60);
	
	public void selectCountry(String country)
	{
		/*
		 * selectCountry.click(); GestureUtils.scrollToText(driver, country);
		 * driver.findElement(By.
		 * xpath("//android.widget.TextView[@resource-id=\"android:id/text1\" and @text="
		 * +country+"]")).click();
		 */
		androidUtils.clickElement(selectCountry);
		GestureUtils.scrollToText(driver, country);
		androidUtils.clickElement(driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"android:id/text1\" and @text='" + country + "']")));
	}
	
	public void enterName(String name)
	{
		androidUtils.setText(nameElement, name);
	}
	
	public void selectGender()
	{
		androidUtils.selectRadioButton(femaleRadioButton);
	}
	
	public ProductListPage clickLetsShopButton()
	{
		androidUtils.clickElement(letsShopButton);
		return new ProductListPage(driver);
	}
	
	public void verifyToastMessage(String expectedText) {
        String actualToast = AndroidUtils.getToastMessage(driver, expectedText);
        if (!actualToast.contains(expectedText)) {
            throw new AssertionError(
                "Expected toast: '" + expectedText + "', but got: '" + actualToast + "'");
        }
    }
	
	public String getToastMessage(AppiumDriver driver, String expectedText) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
	        WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//*[contains(@text,'" + expectedText + "')]")));
	        return toast.getAttribute("text"); // toast.getText() may fail, so prefer "text"
	    } catch (Exception e) {
	        throw new RuntimeException("Toast message not found: " + expectedText, e);
	    }
	}
	

}
