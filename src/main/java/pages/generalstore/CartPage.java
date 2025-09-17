package pages.generalstore;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.AndroidUtils;
import utils.GestureUtils;

public class CartPage {
	
	private AppiumDriver driver;
	
	public CartPage(AppiumDriver driver) {
		this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/toolbar_title")
	private WebElement cartTitle;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
	private WebElement productPrice;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
	private WebElement termsCondition;
	
	@AndroidFindBy(id = "android:id/button1")
	private WebElement termsConditionCloseBtn;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Send me e-mails on discounts related to selected products in future\")")
	private WebElement sendEmailCheckbox;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
	private WebElement visitWebsiteBtn;
	
	AndroidUtils androidUtils = new AndroidUtils(driver, 60);
	
	public String getProdutName(String product)
	{
		androidUtils.isAttributeContainsValue(cartTitle, 60, 3, "text", "Cart");
		return driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/productName\" and @text='"+product+"']")).getText();
	}
	
	public double getSumPriceOfCartProducts()
	{
		List<WebElement> productPrice = driver.findElements(By.id("com.androidsample.generalstore:id/productPrice"));
		double totalSum = 0;
		for (WebElement webElement : productPrice) {
			String amount = webElement.getText();
			Double price = Double.parseDouble(amount.substring(1));
			totalSum = totalSum + price;
		}
		return totalSum;
	}
	
	public double getTotalPurchaseAmount()
	{
		String totalAmount = driver.findElement(By.id("com.androidsample.generalstore:id/totalAmountLbl")).getText();
		return Double.parseDouble(totalAmount.substring(1));
	}
	
	public void clickTermsAndCondtion()
	{
		GestureUtils.longClickGesture(termsCondition);
	}
	
	public void clickCloseTermsCondtionPopup()
	{
		androidUtils.clickElement(termsConditionCloseBtn);
	}
	
	public void checkSendEmailCheckBox()
	{
		androidUtils.selectCheckbox(sendEmailCheckbox, true);
	}
	
	public GooglePage clickOnVisitWebsiteBtn()
	{
		androidUtils.clickElement(visitWebsiteBtn);
		return new GooglePage(driver);
	}
	
	

	
}
