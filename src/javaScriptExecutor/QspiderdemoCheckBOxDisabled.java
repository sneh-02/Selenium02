package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class QspiderdemoCheckBOxDisabled {
public static void main(String[] args) throws InterruptedException {
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--incognito");
	WebDriver driver = new ChromeDriver(options);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demoapps.qspiders.com/ui/checkbox?sublist=0");
	Thread.sleep(2000);
	JavascriptExecutor js=(JavascriptExecutor)driver;
	driver.findElement(By.linkText("Disabled")).click();
	WebElement wp = driver.findElement(By.id("domain_b"));
	js.executeScript("arguments[0].click();", wp);
	WebElement sandles = driver.findElement(By.id("mode_ab"));
	js.executeScript("arguments[0].click();", sandles);
	Thread.sleep(2000);
	WebElement pro = driver.findElement(By.id("asb"));
	js.executeScript("arguments[0].click();", pro);
	Thread.sleep(2000);
	WebElement contine = driver.findElement(By.id("subm"));
	js.executeScript("arguments[0].click();", contine);
	Thread.sleep(2000);
	driver.quit();
	
}
}
