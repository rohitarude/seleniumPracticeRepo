package JavaTest;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.firefox.FirefoxDriver;

public class InvokeTheNewTab_Or_NewWindow {
	
	public static void main (String [] arg) throws IOException {
		
		WebDriver drive = new FirefoxDriver();
		
		drive.get("https://qa-practice.netlify.app/bugs-form");
		
		drive.switchTo().newWindow(WindowType.TAB);
		
		Set<String> handle = drive.getWindowHandles();
		Iterator<String> it = handle.iterator();
		
		String parentWindowID = it.next();
		String childWindowID = it.next();
		
		drive.switchTo().window(childWindowID);
		
		drive.get("https://intellipaat.com/");
		
		
		String courseTitle =drive.findElements(By.xpath("//h4/a[contains(@href, 'https://intellipaat.com/')]")).get(0).getText();
		
		drive.switchTo().window(parentWindowID);
		
		WebElement name = drive.findElement(By.id("firstName"));
		name.sendKeys(courseTitle);
		File file = name.getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(file, new File("logo.png"));
		
		
		System.out.println(name.getRect().getDimension().getHeight());
		System.out.println(name.getRect().getDimension().getWidth());
		
		
	}

}
