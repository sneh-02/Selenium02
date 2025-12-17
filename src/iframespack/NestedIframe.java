package iframespack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIframe {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demo.automationtesting.in/Frames.html");
	driver.findElement(By.linkText("Iframe with in an Iframe")).click();
	
	WebElement parentiframe = driver.findElement(By.xpath("//div[@id='Multiple']/iframe"));
	parentiframe.click();
	WebElement nestediframe = driver.findElement(By.xpath("//div[@class='iframe-container']/iframe"));
	nestediframe.click();
	
	WebElement input = driver.findElement(By.xpath("//input[@type='text']"));
	
	input.sendKeys("Sneh");
//	driver.switchTo().defaultContent();
//	driver.findElement(By.xpath("//nav[@class='navbar navbar-inverse']/div/div[2]/ul/li/a")).click();

	
	
}
}
