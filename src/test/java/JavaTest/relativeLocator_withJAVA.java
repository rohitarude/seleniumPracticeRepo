package JavaTest;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;

import static org.openqa.selenium.support.locators.RelativeLocator.*;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class relativeLocator_withJAVA {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new FirefoxDriver();
		
		driver.get("https://qa-practice.netlify.app/bugs-form");
		
		WebElement name =  driver.findElement(By.id("firstName"));
		String N = driver.findElement(with(By.tagName("label")).above(name)).getText();
		
		System.out.println(N);
		
		WebElement lastName = driver.findElement(By.xpath("(//div/label[@for='lastName'])[1]"));
		
		WebElement surname = driver.findElement(with(By.tagName("input")).below(lastName));
		surname.sendKeys("Arude");
		
		File file =	surname.getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(file, new File("arude.png"));
		
		
		
		WebElement click = driver.findElement(By.xpath("//label[@class='form-check-label']"));
		
		driver.findElement(with(By.tagName("input")).toLeftOf(click)).click();
		
		driver.quit();
		
		

	}

}
