package appium.apidemos;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverManager;
import pages.MainPage;
import pages.PreferencePage;
import pages.ViewsPage;

public class SwipeImageTest extends BaseTest{
	
	@Test
	public void testSwipeImage() {
		
		MainPage main = new MainPage(DriverManager.getDriver());
		ViewsPage viewPage = main.openViews();
		viewPage.openGallary();
		viewPage.openPhotos();
		viewPage.verifyFocusOfSwipeImage("left");
	}
	

}
