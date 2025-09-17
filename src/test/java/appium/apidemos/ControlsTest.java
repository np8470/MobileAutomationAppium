package appium.apidemos;

import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverManager;
import pages.ControlsPage;
import pages.MainPage;
import pages.ViewsPage;

public class ControlsTest extends BaseTest {

	@Test
    public void testEnterTextInDarkThemeControls() {
        MainPage main = new MainPage(DriverManager.getDriver());
        main.openViews();

        ViewsPage views = new ViewsPage(DriverManager.getDriver());
        views.openControls();

        ControlsPage controls = new ControlsPage(DriverManager.getDriver());
        controls.openDarkThemeControls();
        controls.enterText("Hello Appium!");
    }
	
}
