package projectPractice.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import projectPractice.abstractStuff.abstractsComponant;

public class LandingPage extends abstractsComponant {
	
	WebDriver driver;

	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		
	}
	
	
	@FindBy(id = "userEmail")
	WebElement Email;
	
	@FindBy(id = "userPassword")
	WebElement Password;
	
	@FindBy(id ="login")
	WebElement loginP;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorValidationMsg;
	
	
	
	public productCatalogue loginApplication(String email, String password) {
		
		Email.sendKeys(email);
		Password.sendKeys(password);
		loginP.click();
		productCatalogue productCat = new productCatalogue(driver);
		return productCat;

		
	}
	
	public String getErroMassage() throws InterruptedException {
		waitToAppearedEle(errorValidationMsg); 
		return errorValidationMsg.getText();
	}
	
	public void gotopage() {
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	
	}

}
