package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class OmayoSCroll {
public static void main(String[] args) {

	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://omayo.blogspot.com/");
	Actions act=new Actions(driver);
	WebElement ele = driver.findElement(By.xpath("//input[@id='alert1']"));
	act.scrollToElement(ele).perform();
//	act.scrollByAmount(0, 500).perform();
	
}
}
