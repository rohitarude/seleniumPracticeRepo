package endToEndP.tests;

import static org.testng.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.internal.IObject;

import com.google.common.collect.Ordering;

import junit.framework.Assert;
import projectPractice.pageobject.LandingPage;
import projectPractice.pageobject.cartPage;
import projectPractice.pageobject.checkOutPage;
import projectPractice.pageobject.confirmationPage;
import projectPractice.pageobject.orderPage;
import projectPractice.pageobject.productCatalogue;
import selenium.testComponant.BaseTest;
import selenium.testComponant.retry;

public class E2E_Demo extends BaseTest {
	String ProductName = "ZARA COAT 3";
	String countryName = "India";

//	@Test(dataProvider = "getData", groups="Purchase")
//	public void submitOrder(String email , String password , String ProductName) throws IOException

	@Test(dataProvider = "getData", groups = "Purchase" ) //, retryAnalyzer = retry.class
	public void submitOrder(HashMap<String, String> input) throws IOException {

		LandingPage Landing = launchApplication();
		productCatalogue productCat = Landing.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> Products = productCat.productList();
		productCat.getProduct(input.get("product"));
		productCat.addProcductToCart(input.get("product"));
		cartPage CartPage = productCat.goToCartPage();
		Boolean match = CartPage.verifyBProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		checkOutPage CheckOutPage = CartPage.checkout();
		CheckOutPage.selectCountry(countryName);
		confirmationPage Confirm = CheckOutPage.submitProduct();
		String text = Confirm.confirmOrder();
		Assert.assertTrue(text.equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dependsOnMethods = { "submitOrder" })
	public void validationCheckOrders() throws IOException {
		LandingPage Landing = launchApplication();
		productCatalogue productCat = Landing.loginApplication("anshika@gmail.com", "Iamking@000");
		orderPage orderCheck = productCat.goToOrder();
		Assert.assertTrue(orderCheck.verifyBProductDisplay(ProductName));

	}
	
	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "//src//test//java//DataReader//Purches.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}
	
	

}

//HashMap<String, String> map = new HashMap<String, String>();
//
//map.put("email", "anshika@gmail.com");
//map.put("password", "Iamking@000");
//map.put("product", "ZARA COAT 3");
//
//
//HashMap<String, String> map1 = new HashMap<String, String>();
//
//map1.put("email", "anshika@gmail.com");
//map1.put("password", "Iamking@000");
//map1.put("product", "iphone 13 pro");
//@DataProvider
//public Object [][] getData(){
//	
//	 return new Object [][] {{"anshika@gmail.com", "Iamking@000", "ZARA COAT 3" }, {"shetty@gmail.com", "Iamking@000", "iphone 13 pro"} };
//	
//}	
