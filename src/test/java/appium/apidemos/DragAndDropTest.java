package appium.apidemos;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverManager;
import pages.MainPage;
import pages.PreferencePage;
import pages.ViewsPage;

public class DragAndDropTest extends BaseTest{
	
	@Test
	public void testDragAndDrop() {
		
		MainPage main = new MainPage(DriverManager.getDriver());
		ViewsPage viewPage = main.openViews();
		viewPage.openDragAndDrop();
		viewPage.dragAndDropDot(623, 619);
		viewPage.verifyDragAndDropResult("Dropped!");
	}
	

}
