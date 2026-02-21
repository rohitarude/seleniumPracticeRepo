package JavaTest;


import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class streamLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://www.rahulshettyacademy.com/seleniumPractise/#/offers");
		
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
	List<WebElement> Elist = driver.findElements(By.xpath("//tr/td[1]"));
	
	List <String> orignal = Elist.stream().map(s->s.getText()).collect(Collectors.toList());
	
	List <String> sortedList = orignal.stream().sorted().collect(Collectors.toList());
	
	Assert.assertTrue(orignal.equals(sortedList));
	List<String> value;
	
	do {
		
		List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));
		
		value = rows.stream().filter(s->s.getText().contains("Rice")).map(p->getPrice(p)).collect(Collectors.toList());
		value.forEach(s->System.out.println(s));
		
		if (value.size()<1) {
			
			driver.findElement(By.xpath("//a[@aria-label='Next']")).click();
			
		}
		
	} while (value.size()<1);
	


	}

	private static String getPrice(WebElement p) {
		// TODO Auto-generated method stub
		
		String value = p.findElement(By.xpath("following-sibling::td[1]")).getText();
		
		return value;
	}

}
