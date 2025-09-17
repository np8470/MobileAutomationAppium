package appium.browser;

import org.testng.annotations.Test;

import base.BrowserBaseTest;
import base.BrowserDriverManager;
import pages.browser.GooglePage;
import utils.BrowserUtils;

public class BrowserTest extends BrowserBaseTest{
	
	//BrowserUtils browserUtils = new BrowserUtils(DriverManager.getDriver(), 50,2000);
	
	@Test
	public void testBrowserApp()
	{
		BrowserUtils browserUtils = new BrowserUtils(BrowserDriverManager.getDriver(), 50, 2000);
		browserUtils.navigateToUrl("https://www.google.com/");
		GooglePage googlePage = new GooglePage(BrowserDriverManager.getDriver());
		googlePage.searchGoogle("Appium");
	}
}
