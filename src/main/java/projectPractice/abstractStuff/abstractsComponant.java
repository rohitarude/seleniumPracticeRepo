package projectPractice.abstractStuff;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import projectPractice.pageobject.LandingPage;
import projectPractice.pageobject.cartPage;
import projectPractice.pageobject.orderPage;

public class abstractsComponant {

	WebDriver driver;
	
	public abstractsComponant(WebDriver driver) {
		this.driver=driver;
		
	}
	
	@FindBy (xpath="//button[@routerlink='/dashboard/cart']")
	WebElement cartPage;
	
	@FindBy(xpath = "//button[@routerlink='/dashboard/myorders']")
	WebElement orders;
	
	
	public void  waitToAppeared(By findBy) {
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(findBy)));
	} 
	
	
	public void  waitToAppearedEle(WebElement ele) throws InterruptedException {
		
//		Thread.sleep(2000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(ele));
	} 		
	
	
	public void WaitToDispeared(WebElement notify) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.invisibilityOf(notify));

	} 
	
	public cartPage goToCartPage() {
		
		cartPage.click();
		cartPage CartPage = new cartPage(driver);

		return CartPage;

	}
	
	public orderPage goToOrder() {
		
		orders.click();
		
		orderPage OrderPage= new orderPage(driver);
		
		return OrderPage;

		
	}

}
