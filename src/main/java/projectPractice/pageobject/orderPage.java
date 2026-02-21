package projectPractice.pageobject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import projectPractice.abstractStuff.abstractsComponant;

public class orderPage extends abstractsComponant {

	WebDriver driver;
	
	public orderPage(WebDriver driver) {
		
	
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	 
	@FindBy(css = "tr td:nth-of-type(2)")
	List<WebElement> orderProducts;
	
	
	@FindBy(xpath="//li[@class='totalRow'] /button")
	WebElement checkout;
	
	
	
	
	public Boolean verifyBProductDisplay(String ProductName) {
		
		
		Boolean match = orderProducts.stream()
				.anyMatch(orderProducts -> orderProducts.getText().equalsIgnoreCase(ProductName));
		return match;
	}
	

	
	public checkOutPage checkout() {
		
		checkout.click();
		
	checkOutPage CheckOutPage = new checkOutPage(driver);
	return CheckOutPage;
	
}
	
}
