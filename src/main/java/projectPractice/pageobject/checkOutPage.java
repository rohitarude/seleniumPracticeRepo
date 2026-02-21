package projectPractice.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import projectPractice.abstractStuff.abstractsComponant;

public class checkOutPage extends abstractsComponant {
	
	WebDriver driver;

	public checkOutPage(WebDriver driver) {
		super(driver);
		
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement Country;
	
	@FindBy(css=".ta-item:nth-of-type(2)")
	WebElement selectCountry;
	
	@FindBy (css=".action__submit")
	WebElement submit;
	
	
	By ele = By.cssSelector(".ta-item");
	
	
	
	public void selectCountry(String countryName) {
	
	Actions selectCont = new Actions(driver);

		selectCont.sendKeys(Country, countryName).build()
				.perform();
		waitToAppeared(ele);
		selectCountry.click();
		
		}
	
	public confirmationPage submitProduct() {
		submit.click();
		confirmationPage Confirm = new confirmationPage(driver);
		return Confirm;
	}

}
