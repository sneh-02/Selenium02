package popUp;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.service.DriverService;

import utilityClass.BaseClass;

public class MultipleWindow extends BaseClass {
public static void main(String[] args) throws InterruptedException {
	String expected_url="https://x.com/nopCommerce";
	preCondition();
	String parentHandle=driver.getWindowHandle();
	Thread.sleep(2000);
	//System.out.println(parentHandle);
	Actions act=new Actions(driver);
	act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
	Thread.sleep(2000);
	  List<WebElement> ecommerce_links = driver.findElements(By.xpath("//a[@target='_blank']"));
	for (WebElement web : ecommerce_links) {
		web.click();
		Thread.sleep(2000);
		
	}
	
	Set<String> childHandle = driver.getWindowHandles();
	System.out.println(childHandle);
	for (String str : childHandle) {
		driver.switchTo().window(str);
		String actual_url=driver.getCurrentUrl();
		Thread.sleep(2000);
		if (actual_url.equals(expected_url)) {
			
			driver.findElement(By.xpath("//span[text()='Create account']")).click();
			Thread.sleep(5000);
		}
	}
}
}
