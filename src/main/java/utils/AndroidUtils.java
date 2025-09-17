package utils;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class AndroidUtils {

    private AppiumDriver driver;
    private WebDriverWait wait;
    private long defaultTimeout;

    public AndroidUtils(AppiumDriver driver, long defaultTimeout) {
        this.driver = driver;
        this.defaultTimeout = defaultTimeout;
    }
    
    // Generic FluentWait builder
    private FluentWait<AppiumDriver> getFluentWait(long timeoutSeconds, long pollingMillis) {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofMillis(pollingMillis))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);
    }

    // Wait until element is visible
    public WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    // Wait until element is clickable
    public WebElement waitForClickability(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // Click element
	/*
	 * public void clickElement(WebElement element) {
	 * waitForClickability(element).click(); }
	 */
    
    public boolean clickElement(WebElement element) {
        try {
            getFluentWait(defaultTimeout, 5).until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            return true;
        } catch (Exception e) {
            System.out.println("❌ Failed to click element: " + e.getMessage());
            return false;
        }
    }

    // Set text in input field
    public void setText(WebElement element, String text) {
    	getFluentWait(defaultTimeout, 5).until(ExpectedConditions.visibilityOf(element));
    	element.clear();
    	element.sendKeys(text);
		/*
		 * WebElement el = waitForVisibility(element); el.clear(); el.sendKeys(text);
		 */
    }

    // Get element text
    public String getText(WebElement element) {
    	getFluentWait(defaultTimeout, 5).until(ExpectedConditions.visibilityOf(element));
    	return element.getText();
        //return waitForVisibility(element).getText();
    }
    
    public String getAttributeValue(WebElement element, String attributeName) {
    	getFluentWait(defaultTimeout, 5).until(ExpectedConditions.visibilityOf(element));
    	return element.getAttribute(attributeName);
        //return waitForVisibility(element).getText();
    }
    
    public static String getToastMessage(AppiumDriver driver, String expectedText) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

            // Dynamically locate toast every time (no cached WebElement)
            WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[contains(@text,'" + expectedText + "')]")));

            return toast.getAttribute("text"); // safer than getText()
        } catch (Exception e) {
            throw new RuntimeException("Toast message not found: " + expectedText, e);
        }
    }

    // ✅ Checkbox handling
    public void selectCheckbox(WebElement element, boolean shouldBeChecked) {
    	getFluentWait(defaultTimeout, 5).until(ExpectedConditions.visibilityOf(element));
        //WebElement el = waitForVisibility(element);
        boolean isChecked = element.isSelected();
        if (shouldBeChecked && !isChecked) {
        	element.click();
        } else if (!shouldBeChecked && isChecked) {
        	element.click();
        }
    }

    // ✅ Radio button handling
    public void selectRadioButton(WebElement element) {
    	getFluentWait(defaultTimeout, 5).until(ExpectedConditions.visibilityOf(element));
        //WebElement el = waitForVisibility(element);
        if (!element.isSelected()) {
        	element.click();
        }
    }
    
    /** Select radio button by visible text */
    public void selectRadioButton(By groupLocator, String visibleText) {
        List<WebElement> options = driver.findElements(groupLocator);
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(visibleText)) {
                if (!option.isSelected()) {
                    option.click();
                }
                break;
            }
        }
    }

    // ✅ Dropdown handling (visible text)
    public void selectDropdownByVisibleText(WebElement element, String visibleText) {
        WebElement el = waitForVisibility(element);
        Select dropdown = new Select(el);
        dropdown.selectByVisibleText(visibleText);
    }

    // Dropdown by value
    public void selectDropdownByValue(WebElement element, String value) {
        WebElement el = waitForVisibility(element);
        Select dropdown = new Select(el);
        dropdown.selectByValue(value);
    }

    // Dropdown by index
    public void selectDropdownsByIndex(WebElement element, int index) {
        WebElement el = waitForVisibility(element);
        Select dropdown = new Select(el);
        dropdown.selectByIndex(index);
    }
    
    /** Select dropdown/spinner option by visible text */
    public void selectDropdownOption(WebElement dropdownElement, String optionText) {
        // Open dropdown
        clickElement(dropdownElement);

        // Dropdown options usually appear as android.widget.CheckedTextView
        By optionLocator = By.xpath("//android.widget.CheckedTextView[@text='" + optionText + "']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(optionLocator)).click();
    }

    /** Select dropdown/spinner option by index */
    public void selectDropdownByIndex(WebElement dropdownElement, int index) {
        clickElement(dropdownElement);
        List<WebElement> options = driver.findElements(By.className("android.widget.CheckedTextView"));
        if (index >= 0 && index < options.size()) {
            options.get(index).click();
        } else {
            throw new IllegalArgumentException("Invalid dropdown index: " + index);
        }
    }

    /** Check if checkbox is selected */
    public boolean isCheckboxChecked(WebElement checkboxElement) {
        WebElement checkbox = waitForVisibility(checkboxElement);
        return "true".equalsIgnoreCase(checkbox.getAttribute("checked")) || checkbox.isSelected();
    }

    /** Select checkbox (if not already selected) */
    public void selectCheckbox(WebElement checkboxElement) {
        WebElement checkbox = waitForVisibility(checkboxElement);
        if (!isCheckboxChecked(checkbox)) {
            checkbox.click();
        }
    }

    /** Deselect checkbox (if selected) */
    public void deselectCheckbox(WebElement checkboxElement) {
        WebElement checkbox = waitForVisibility(checkboxElement);
        if (isCheckboxChecked(checkbox)) {
            checkbox.click();
        }
    }

    /** Toggle checkbox */
    public void toggleCheckbox(WebElement checkboxElement) {
        waitForVisibility(checkboxElement).click();
    }
    
    /** Change orientation */
    public void rotateLandscape() {
    	((AndroidDriver) driver).rotate(ScreenOrientation.LANDSCAPE);
    }

    public void rotatePortrait() {
    	((AndroidDriver) driver).rotate(ScreenOrientation.PORTRAIT);
    }
    
    /** Press Android hardware keys */
    public void pressBack() {
        ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));
    }

    public void pressHome() {
        ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.HOME));
    }

    /** Hide keyboard */
    public void hideKeyboard() {
        ((AndroidDriver) driver).hideKeyboard();
    }
    
	/*
	 * public boolean isDisplayed(final WebElement element, int timeoutInSeconds,
	 * int pollingInMillis) { try { FluentWait<AppiumDriver> wait = new
	 * FluentWait<>(driver) .withTimeout(Duration.ofSeconds(timeoutInSeconds))
	 * .pollingEvery(Duration.ofMillis(pollingInMillis))
	 * .ignoring(NoSuchElementException.class)
	 * .ignoring(StaleElementReferenceException.class);
	 * 
	 * return wait.until((Function<AppiumDriver, Boolean>) drv -> { try { return
	 * element.isDisplayed(); } catch (Exception e) { return false; } });
	 * 
	 * } catch (TimeoutException e) { return false; } }
	 */
    
    
 // Wait until element is visible
    public boolean isDisplayed(WebElement element, long timeoutSeconds, long pollingMillis) {
        try {
            getFluentWait(timeoutSeconds, pollingMillis).until(ExpectedConditions.visibilityOf(element));
            return element.isDisplayed();
        } catch (Exception e) {
            System.out.println("⚠️ Element not visible within timeout: " + e.getMessage());
            return false;
        }
    }
    
    public boolean isAttributeContainsValue(WebElement element, long timeoutSeconds, long pollingMillis, String attribute, String value) {
        try {
            getFluentWait(timeoutSeconds, pollingMillis).until(ExpectedConditions.attributeContains(element, attribute, value));
            return element.isDisplayed();
        } catch (Exception e) {
            System.out.println("⚠️ Element not visible within timeout: " + e.getMessage());
            return false;
        }
    }

    /** Wait until element is visible + enabled (clickable if applicable). Returns false if not within timeout. */
    public boolean isEnabled(final WebElement element, int timeoutInSeconds, int pollingInMillis) {
        try {
            FluentWait<AppiumDriver> wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                    .pollingEvery(Duration.ofMillis(pollingInMillis))
                    .ignoring(NoSuchElementException.class)
                    .ignoring(StaleElementReferenceException.class);

            return wait.until((Function<AppiumDriver, Boolean>) drv -> {
                try {
                    if (!element.isDisplayed()) return false;

                    // If it's inherently clickable
                    String tag = element.getTagName().toLowerCase();
                    if (tag.contains("button") || tag.contains("a") || tag.contains("input")) {
                        return element.isEnabled() && element.isDisplayed();
                    }

                    return element.isEnabled();
                } catch (Exception e) {
                    return false;
                }
            });

        } catch (TimeoutException e) {
            return false;
        }
    }

    
}
