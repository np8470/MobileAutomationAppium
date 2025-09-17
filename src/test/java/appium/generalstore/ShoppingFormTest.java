package appium.generalstore;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import base.DriverManager;
import pages.generalstore.CartPage;
import pages.generalstore.GeneralStoreFormPage;
import pages.generalstore.GooglePage;
import pages.generalstore.ProductListPage;
import pages.generalstore.SplashPage;
import utils.ContextManager;

public class ShoppingFormTest extends BaseTest {

	@Test(priority = 1)
	public void testVerifyToastMessage() {
		  SplashPage splashPage = new SplashPage(DriverManager.getDriver());
		  GeneralStoreFormPage generalStoreFormPage = splashPage.clickOnSplashScreen();
		  generalStoreFormPage.selectCountry("Canada");
		  generalStoreFormPage.selectGender();
		  generalStoreFormPage.clickLetsShopButton();
		  generalStoreFormPage.verifyToastMessage("Please enter your name");
	}
	
	@Test(priority = 2)
	public void testFillForm() {
		  SplashPage splashPage = new SplashPage(DriverManager.getDriver());
		  GeneralStoreFormPage generalStoreFormPage = splashPage.clickOnSplashScreen();
		  generalStoreFormPage.selectCountry("Canada");
		  generalStoreFormPage.enterName("Automation");
		  generalStoreFormPage.selectGender();
		  generalStoreFormPage.clickLetsShopButton();
	}
	
	@Test(priority = 3)
	public void testAddToCartProduct() {
		  SplashPage splashPage = new SplashPage(DriverManager.getDriver());
		  GeneralStoreFormPage generalStoreFormPage = splashPage.clickOnSplashScreen();
		  generalStoreFormPage.selectCountry("Canada");
		  generalStoreFormPage.enterName("Automation");
		  generalStoreFormPage.selectGender();
		  generalStoreFormPage.clickLetsShopButton();
		  ProductListPage productListPage = new ProductListPage(DriverManager.getDriver());
		  productListPage.scrollAndSelectProduct("Converse All Star");
		  productListPage.scrollAndSelectProduct("Jordan 6 Rings");
		  CartPage cartPage = productListPage.clickCartButton();
		  String cartFirstProductName = cartPage.getProdutName("Converse All Star");
		  String cartSecondProductName = cartPage.getProdutName("Jordan 6 Rings");
		  Assert.assertEquals(cartFirstProductName, "Converse All Star");
		  Assert.assertEquals(cartSecondProductName, "Jordan 6 Rings");
		  Assert.assertEquals(cartPage.getSumPriceOfCartProducts(), cartPage.getTotalPurchaseAmount());
		  cartPage.clickTermsAndCondtion();
		  cartPage.clickCloseTermsCondtionPopup();
		  cartPage.checkSendEmailCheckBox();
		  GooglePage googlePage = cartPage.clickOnVisitWebsiteBtn();
		  
		  //Switch From Native app to Web view
		  
		  ContextManager contextManager = new ContextManager(DriverManager.getDriver());
		  contextManager.listAllContexts();
		  contextManager.switchToContext("WEBVIEW_com.androidsample.generalstore", 5);
		  
		  googlePage.searchGoogle("Appium");
		  
		  contextManager.switchToNative();
		  //contextManager.switchToContext("NATIVE_APP", 5);
		  
	}

}
