package generalAutomationTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class VerifyWebPage {
	
	@Test
	public void verifysearch() throws InterruptedException {
	
	WebDriverManager.firefoxdriver().setup();
	 WebDriver driver = new FirefoxDriver();

     driver.get("https://www.google.com");
		
     WebElement ele = driver.findElement(By.name("q"));
     String expectedText = "World Cricket Championship 3";
     ele.sendKeys(expectedText);
     ele.submit();
     Thread.sleep(2000); 
     driver.quit();

	}
}
