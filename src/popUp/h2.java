package popUp;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import utilityClass.BaseClass;

public class h2 extends BaseClass {
public static void driver() throws InterruptedException
{ 
	String expected_url=null;
	String actual_url=null;
	
	preCondition();
	String parentHandle=driver.getWindowHandle();
	Thread.sleep(2000);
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
			actual_url=driver.getCurrentUrl();
			Thread.sleep(2000);
			if (actual_url.equals(expected_url)) {
				
				driver.findElement(By.xpath("//div[@class='nav__links-container']/a")).click();
				Thread.sleep(5000);
			}
		}
}
}
