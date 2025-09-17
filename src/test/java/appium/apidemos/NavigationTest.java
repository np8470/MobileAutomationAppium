package appium.apidemos;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverManager;
import pages.MainPage;
import pages.ViewsPage;

public class NavigationTest extends BaseTest {

	@Test
    public void testNavigateToViews() {
        MainPage main = new MainPage(DriverManager.getDriver());
        main.openViews();

        ViewsPage views = new ViewsPage(DriverManager.getDriver());
        views.openControls();
    }
	
}
