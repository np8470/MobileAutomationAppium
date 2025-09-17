package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.AndroidUtils;
import utils.GestureUtils;

public class ViewsPage {

	private AppiumDriver driver;

    public ViewsPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @FindBy(xpath = "//android.widget.TextView[@text='Controls']")
    private WebElement controlsMenu;
    
    @AndroidFindBy(accessibility =  "Expandable Lists")
    private WebElement expandableLists;
    
    @AndroidFindBy(accessibility = "1. Custom Adapter")
    private WebElement customAdapter;
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"People Names\"]")
    private WebElement peopleNames;
    
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sample menu\")")
    private WebElement sampleMenu;
    
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"WebView\")")
    private WebElement webView;
    
    @AndroidFindBy(accessibility = "Gallery")
    private WebElement gallery;
    
    @AndroidFindBy(accessibility = "1. Photos")
    private WebElement photos;
    
    @AndroidFindBy(xpath = "(//android.widget.ImageView[1])")
    private WebElement firstPhotos;
    
    @AndroidFindBy(accessibility = "Drag and Drop")
    private WebElement dragAndDrop;
    
    @AndroidFindBy(id = "io.appium.android.apis:id/drag_dot_1")
    private WebElement firstDragDot;
    
    @AndroidFindBy(id = "io.appium.android.apis:id/drag_result_text")
    private WebElement dragResultText;
    
    AndroidUtils androidUtils = new AndroidUtils(driver, 60);

    public void openControls() {
    	androidUtils.clickElement(controlsMenu);
        //controlsMenu.click();
    }
    
    public void openExpandableLists()
    {
    	androidUtils.clickElement(expandableLists);
    	//expandableLists.click();
    }
	
    public void openCustomAdapter()
    {
    	androidUtils.clickElement(customAdapter);
    	//customAdapter.click();
    }
    
    public void openPeopleNames()
    {
    	GestureUtils.longClickGesture(peopleNames);
    }
    
    public boolean verifySampleMenu()
    {
    	return androidUtils.isDisplayed(sampleMenu, 60, 5);
    	//return sampleMenu.isDisplayed();
    }
    
    public void openWebView(String text)
    {
    	//driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"));
    	//GestureUtils.scrollToText(text);
    	GestureUtils.scrollToText(driver, text);
    }
    
    //public void openGallary(String text)
    public void openGallary()
    {
    	//driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"));
    	//GestureUtils.scrollToText(text);
    	//GestureUtils.scrollToText(driver, text);
    	//GestureUtils.scrollToTextGestures(gallery)
    	gallery.click();
    }
    
    public void openPhotos()
    {
    	photos.click();
    }
    
    public void verifyFocusOfSwipeImage(String direction)
    {
    	Assert.assertEquals(firstPhotos.getAttribute("focusable"), "true");
    	GestureUtils.swipeGestures(firstPhotos, direction);
    	Assert.assertEquals(firstPhotos.getAttribute("focusable"), "false");
    }
    
    public void openDragAndDrop()
    {
    	dragAndDrop.click();
    }
    
    public void dragAndDropDot(int endPointX, int endPointY)
    {
    	GestureUtils.dragGesture(firstDragDot, endPointX, endPointY);
    }
    
    public void verifyDragAndDropResult(String resultText)
    {
    	Assert.assertEquals(dragResultText.getText(), resultText);
    }
}
