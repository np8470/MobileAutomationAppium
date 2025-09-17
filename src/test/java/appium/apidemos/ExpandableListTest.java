package appium.apidemos;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverManager;
import pages.MainPage;
import pages.PreferencePage;
import pages.ViewsPage;

public class ExpandableListTest extends BaseTest{
	
	@Test
	public void testOpenPeopleNames() {
		
		MainPage main = new MainPage(DriverManager.getDriver());
		ViewsPage viewPage = main.openViews();
		viewPage.openExpandableLists();
		viewPage.openCustomAdapter();
		viewPage.openPeopleNames();
		Assert.assertTrue(viewPage.verifySampleMenu());
	}
	

}
