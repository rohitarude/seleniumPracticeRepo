package projectPractice.pageobject;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import projectPractice.abstractStuff.abstractsComponant;

public class productCatalogue extends abstractsComponant {
	
	WebDriver driver; 

	public productCatalogue(WebDriver driver) {
		super(driver);
	
			this.driver=driver;
			PageFactory.initElements(driver, this);
	}

	
	@FindBy (css = ".mb-3")
	List<WebElement> products;
	
	@FindBy (css = ".ng-animating")
	WebElement spinner; 
	
	
	By product = By.cssSelector(".mb-3");
	By p = By.cssSelector(".card-body b");
	By AddCart = By.cssSelector(".card-body button:last-of-type");
	By toast = By.id("toast-container");
	
	
	public List<WebElement> productList() {
		
		waitToAppeared(product);
		return products;
	}
	
	 
	public WebElement getProduct(String ProductName) {
		WebElement prod = productList().stream().filter(product -> product.findElement(p).getText().equals(ProductName)).findFirst().orElse(null);
		return prod;
	}
	
	
	public void addProcductToCart(String ProductName) {
		
		WebElement prod = getProduct(ProductName);
		prod.findElement(AddCart).click();
		waitToAppeared(toast);
		WaitToDispeared(spinner);
	
		
	}

}
