package projectPractice.pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import projectPractice.abstractStuff.abstractsComponant;

public class cartPage extends abstractsComponant{

	WebDriver driver;
	public cartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	@FindBy(css = ".cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(xpath="//li[@class='totalRow'] /button")
	WebElement checkout;
	
	
	
	 

	
	
	public Boolean verifyBProductDisplay(String ProductName) {
		
		
		Boolean match = cartProducts.stream()
				.anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(ProductName));
		return match;
	}
	
	public checkOutPage checkout() {
		
		checkout.click();
		
	checkOutPage CheckOutPage = new checkOutPage(driver);
	return CheckOutPage;
		
	}
	


}
