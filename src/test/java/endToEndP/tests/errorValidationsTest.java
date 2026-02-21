package endToEndP.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import junit.framework.Assert;
import projectPractice.pageobject.LandingPage;
import projectPractice.pageobject.cartPage;
import projectPractice.pageobject.productCatalogue;
import selenium.testComponant.BaseTest;

public class errorValidationsTest extends BaseTest {
	
	
	@Test
	public void errorLoginValidation() throws IOException, InterruptedException {
		
		String ProductName = "ZARA COAT 3";
		LandingPage Landing = launchApplication();
		productCatalogue productCat = Landing.loginApplication("anshika@gmail.com", "Iamking1@000");
		Assert.assertEquals("Incorrect email address", Landing.getErroMassage());
		
		
	} 	

	@Test
	public void errorProductName() throws IOException {
		
		String ProductName = "ZARA COAT 3";
		String countryName = "India";
		LandingPage Landing = launchApplication();
		productCatalogue productCat = Landing.loginApplication("anshika@gmail.com", "Iamking@000");
		List<WebElement> Products = productCat.productList();
		productCat.getProduct(ProductName);
		productCat.addProcductToCart(ProductName);
		cartPage CartPage = productCat.goToCartPage();
		Boolean match = CartPage.verifyBProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
	}
}
