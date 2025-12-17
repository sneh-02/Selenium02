package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	driver.findElement(By.id("small-searchterms")).sendKeys("laptops");
	driver.findElement(By.cssSelector("input[type='submit']")).click();
	//whenever  we go with id and css selector then we don't follow the syntax we can go 
	driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("iphone17");
	
	driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
	
	
	Thread.sleep(3000);
	
	driver.close();
	
	
	
}
}
