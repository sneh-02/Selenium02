package basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class FindElements {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	driver.navigate().to("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	//methode one to find multiple elements
	List<WebElement> community_poll = driver.findElements(By.name("pollanswers-1"));
	for (WebElement web : community_poll) {
		web.click();
		Thread.sleep(2000);
	}
	
	//Method 2 for handling multiple elements
	 List<WebElement> links = driver.findElements(By.xpath("//div[@class='header-links']/ul/li/a"));
	for (WebElement web : links) {
		web.click();
		Thread.sleep(1000);
		
		driver.navigate().back();
		
	}
	Thread.sleep(2000);
	driver.quit();
}
}
