package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class QspiderButtonDisabled {
public static void main(String[] args) throws InterruptedException {
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--incognito");
	WebDriver driver = new ChromeDriver(options);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demoapps.qspiders.com/ui/button/buttonDisabled?sublist=4");
	Thread.sleep(2000);
	JavascriptExecutor js=(JavascriptExecutor)driver;
//	 driver.findElement(By.xpath("//div[@class='pt-16']/div/ul/li[5]")).click();
	driver.findElement(By.linkText("Disabled")).click();
	 
    
		WebElement check_box = driver.findElement(By.id("submit"));
		 js.executeScript("arguments[0].click();", check_box);
		WebElement sumbit_button = driver.findElement(By.id("submitButton"));
		js.executeScript("arguments[0].click();", sumbit_button);
		
	Thread.sleep(2000);
	driver.quit();
}
}
