package JavaTest;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.asserts.SoftAssert;

public class brokenLinksCheck {

	public static void main(String[] args) throws MalformedURLException, IOException {


		FirefoxDriver driver= new FirefoxDriver();
		
		SoftAssert soft=new SoftAssert();
		
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		
		List<WebElement> links =driver.findElements(By.xpath("//li[@class='gf-li'] //a"));
		
		for (WebElement link : links) {
			
			String url = link.getAttribute("href");
			
			System.out.println(url);
			 
			HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int responseCode = conn.getResponseCode();
			System.out.println(responseCode);
			
			soft.assertTrue(responseCode > 400 , "broken link is: "+url+"and responseCode is "+responseCode);
			
		}
		soft.assertAll();
		
		
		
		
		
		
	}

}
