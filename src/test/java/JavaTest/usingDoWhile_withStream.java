package JavaTest;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class usingDoWhile_withStream {
	
	
	public static void main(String[] args) {
		
		Scanner Scan = new Scanner(System.in);
		
		System.out.println("Enter product name : ");
		String fruit = Scan.next();
		
			
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
				
		driver.findElement(By.xpath("//tr/th[1]")).click();
			
			
			
		  List<String> price1;
		do {
			  
			  List<WebElement> elementList =driver.findElements(By.xpath("//tr/td[1]"));
			 	 price1 = elementList.stream().filter(s->s.getText().contains(fruit)).map(s->getVeggiesPrice(s))
			 							.collect(Collectors.toList());
			 	 price1.forEach(s->System.out.println("Price for Rice: " +s));
			 	 
			 	 if(price1!=null) {
			 	      List<String> discount = elementList.stream().filter(s->s.getText().contains(fruit)).map(s->getDiscountPrice(s))
			 							.collect(Collectors.toList());
			 				 discount.forEach(s->System.out.println("discount in Rice : " +s));
			 	               }
			 			
			 		if (price1.size()<1) {
							
			 					driver.findElement(By.xpath("(//li/a[@role=\"button\"])[7]")).click();
			 					
			 			}
			
		} while (price1.size()<1);
 			
	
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

