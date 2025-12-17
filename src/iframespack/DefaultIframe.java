package iframespack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class DefaultIframe {
public static void main(String[] args) {
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--incognito");
	WebDriver driver = new ChromeDriver(options);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
	driver.findElement(By.linkText("Default")).click();
	driver.switchTo().frame(0);
	driver.findElement(By.xpath("//input[@id='username']")).sendKeys("Admin@gmail.com");
	driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Admin@123");
	driver.findElement(By.xpath("//button[@id='submitButton']")).click();
	
	
}
}
