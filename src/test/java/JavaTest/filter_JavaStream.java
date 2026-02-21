package JavaTest;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class filter_JavaStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		driver.findElement(By.id("search-field")).sendKeys("rice");
		
		List<WebElement> vaggiesList = driver.findElements(By.xpath("//tr/td[1]"));
		
		List<WebElement> filterList = vaggiesList.stream().filter(vaggie->vaggie.getText().contains("Rice"))
				.collect(Collectors.toList());
		
		
		Assert.assertEquals(vaggiesList.size(), filterList.size());
	}

}
