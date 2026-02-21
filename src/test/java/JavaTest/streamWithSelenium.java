package JavaTest;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class streamWithSelenium {
	
	public static void main (String [] arg) {
	
	WebDriver driver = new FirefoxDriver();
		
	driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
	driver.findElement(By.xpath("//tr/th[1]")).click();
		
 	List<WebElement> elementList =	 driver.findElements(By.xpath("//tr/td[1]"));
	 
	List<String>  orignalList = elementList.stream().map(s->s.getText()).collect(Collectors.toList());
	 
	//sortedList
	 
	List<String> sortedList = orignalList.stream().sorted().collect(Collectors.toList());
	 
	Assert.assertTrue(orignalList.equals(sortedList));
 	
 	String fruit = "Beans";
	
	List<String> price = elementList.stream().filter(s->s.getText().contains(fruit)).map(s->getVeggiesPrice(s))
	.collect(Collectors.toList());
	
	if(price != null) {
		
		List<String> discount = elementList.stream().filter(s->s.getText().contains(fruit)).map(s->getDiscountPrice(s))
				.collect(Collectors.toList());
		discount.forEach(s->System.out.println("discount : " +s));
				
		
	}
	
	
	price.forEach(s->System.out.println("price :" +s));
	
		  
		
	}

	private static String getDiscountPrice(WebElement s) {
		// TODO Auto-generated method stub
		
		String discountP = s.findElement(By.xpath("following-sibling::td[1] /following-sibling::td[1]")).getText();
		
		return discountP;
	}

	private static String getVeggiesPrice(WebElement s) {
		// TODO Auto-generated method stub
		
	String priceValue =	s.findElement(By.xpath("following-sibling::td[1]")).getText();
		
		return priceValue;
	}

}
