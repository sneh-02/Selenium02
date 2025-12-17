	package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class QspiderDemoTexfieldDisabled {
public static void main(String[] args) throws InterruptedException {
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--incognito");
	WebDriver driver = new ChromeDriver(options);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//li[contains(text(),'Disabled')]")).click();
	Thread.sleep(2000);
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	WebElement disabled_name = driver.findElement(By.id("name"));
	js.executeScript("arguments[0].value='Kavyaa';", disabled_name);
	WebElement disabled_email = driver.findElement(By.id("email"));
	
	js.executeScript("arguments[0].value='kavyaagarwal11@gmail.com';", disabled_email);
	WebElement disabled_pass = driver.findElement(By.id("password"));
	js.executeScript("arguments[0].value='8963457212';", disabled_pass);
	Thread.sleep(2000);
	WebElement register = driver.findElement(By.xpath("//button[contains(text(),'Register')]"));
	js.executeScript("arguments[0].click()", register);
	System.out.println("complete");
	driver.quit();
}
}
