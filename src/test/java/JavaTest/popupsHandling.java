package JavaTest;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class popupsHandling {

	public static void main(String[] args) throws IOException {
		
		
        // Set Firefox options
        FirefoxOptions options = new FirefoxOptions();

        // 1️ > Accept insecure certificates (optional)
        options.setAcceptInsecureCerts(true);

        // 2️ > Disable pop-up blocking
        options.addPreference("dom.disable_open_during_load", false);

        // 3️> Disable notification popups (like location or alerts)
        
        options.addPreference("permissions.default.desktop-notification", 1);
        options.addPreference("permissions.default.geo", 1);
		
		
		FirefoxDriver driver = new FirefoxDriver(options);

//		driver.get("https://expired.badssl.com/");
	
		driver.get("https://www.spicejet.com/");
		
		File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		FileUtils.copyFile(src,new File("R:\\Gallery\\screenshots\\screenshots.png"));
		
		
		

	}

}
