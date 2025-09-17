package utils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class BrowserUtils {

    private WebDriver driver;
    private int timeout;
    private int polling;

    public BrowserUtils(WebDriver driver, int timeoutInSeconds, int pollingInMillis) {
        this.driver = driver;
        this.timeout = timeoutInSeconds;
        this.polling = pollingInMillis;
    }

    /** -------------------- FLUENT WAIT HELPER -------------------- **/
    private <T> T fluentWait(java.util.function.Function<? super WebDriver, T> condition) {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofMillis(polling))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .until(condition);
    }

    /** -------------------- NAVIGATION -------------------- **/

    public void navigateToUrl(String url) {
        driver.get(url);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void goBack() {
        driver.navigate().back();
    }

    public void goForward() {
        driver.navigate().forward();
    }

    /** -------------------- ELEMENT ACTIONS -------------------- **/

    public WebElement waitForVisibility(By locator) {
        return fluentWait(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void click(By locator) {
        waitForVisibility(locator).click();
    }

    public void setText(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    public boolean isElementDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** -------------------- JS EXECUTOR METHODS -------------------- **/

    private JavascriptExecutor js() {
        return (JavascriptExecutor) driver;
    }

    public void jsClick(By locator) {
        WebElement element = waitForVisibility(locator);
        js().executeScript("arguments[0].click();", element);
    }

    public void scrollIntoView(By locator) {
        WebElement element = waitForVisibility(locator);
        js().executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void highlightElement(By locator) {
        WebElement element = waitForVisibility(locator);
        js().executeScript("arguments[0].style.border='3px solid red'", element);
    }

    public void setValueWithJS(By locator, String value) {
        WebElement element = waitForVisibility(locator);
        js().executeScript("arguments[0].value='" + value + "';", element);
    }

    public void scrollByPixels(int x, int y) {
        js().executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
    }

    public Object executeJS(String script, Object... args) {
        return js().executeScript(script, args);
    }

    /** -------------------- WINDOW HANDLING -------------------- **/

    public void switchToWindow(String partialTitle) {
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            driver.switchTo().window(handle);
            if (driver.getTitle().contains(partialTitle)) {
                return;
            }
        }
        throw new RuntimeException("❌ No window found with title containing: " + partialTitle);
    }

    /** -------------------- ALERTS -------------------- **/

    public void acceptAlert() {
        fluentWait(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    public void dismissAlert() {
        fluentWait(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().dismiss();
    }

    public String getAlertText() {
        fluentWait(ExpectedConditions.alertIsPresent());
        return driver.switchTo().alert().getText();
    }

    /** -------------------- PAGE LOAD -------------------- **/

    public void waitForPageLoad() {
        fluentWait(driver -> {
            String readyState = (String) js().executeScript("return document.readyState");
            return readyState.equals("complete");
        });
        System.out.println("✅ Page fully loaded.");
    }

    
    /** -------------------- SCREENSHOT -------------------- **/

    public String takeScreenshot(String filePath) {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(filePath);
        try {
            FileUtils.copyFile(srcFile, destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return destFile.getAbsolutePath();
    }
}
