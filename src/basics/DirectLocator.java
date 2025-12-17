package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DirectLocator {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver = new ChromeDriver();
	 
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	WebElement searchfield =driver.findElement(By.tagName("input"));
	searchfield.sendKeys("PlayStation 5");
	Thread.sleep(5000);
//	driver.findElement(By.className("button-1 search-box-button")).click(); //1) if the class name contains the multiple spaces i.e(multiple classes) then do not go for the class name locator
	                        // if attribute value  contains space then it will not find the element and return invalid selector
	//2) it will find multiple elements
	driver.findElement(By.className("button-1")).click();
	
	Thread.sleep(5000);
	driver.close();
}
}
