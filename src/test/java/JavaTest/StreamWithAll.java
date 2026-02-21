package JavaTest;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import junit.framework.Assert;

public class StreamWithAll {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://www.rahulshettyacademy.com/seleniumPractise/#/offers");
		
		 driver.findElement(By.id("search-field")).sendKeys("Rice");
		
		
		List<WebElement> originalList = driver.findElements(By.xpath("//tr/td[1]"));
		
		List <WebElement> filterList = originalList.stream().filter(s->s.getText().contains("Rice")).collect(Collectors.toList());
		
		Assert.assertEquals(originalList.size(), filterList.size());
		
		driver.quit();
		
		

	}

}
