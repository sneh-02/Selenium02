package popUp;

import java.security.PublicKey;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import utilityClass.BaseClass;

public class HomeworkWindowHandleBatch extends BaseClass {
public static void homepageSearch() throws InterruptedException
{
	preCondition();

	WebElement field = driver.findElement(By.id("small-searchterms"));
	String passed_data="Mobile";
	field.sendKeys(passed_data);
	field.click();
	System.out.println("HomeSearch Done");
	
}
public static void pageScroll() throws InterruptedException
{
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
	
}
public static void googleSubscribe() throws InterruptedException
{
	  pageScroll();
	 String expected_url="https://workspaceupdates.googleblog.com/2023/04/new-community-features-for-google-chat-and-an-update-currents%20.html";
		
	  Set<String> childHandle = driver.getWindowHandles();
		System.out.println(childHandle);
		for (String str : childHandle) {
			driver.switchTo().window(str);
			String actual_url=driver.getCurrentUrl();
			Thread.sleep(2000);
			if (actual_url.equals(expected_url)) {
				
				driver.findElement(By.xpath("//div[@class='nav__links-container']/a")).click();
				Thread.sleep(5000);
			}
		}
		System.out.println("Google Task Done");
		posCondition1();
		posCondition2();
	
}
public static void twitter() throws InterruptedException
{
	preCondition();
	pageScroll();
	String expected_url="https://x.com/nopCommerce";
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
	System.out.println("Twitter Task  Done");
	posCondition1();
	posCondition2();
}
public static void faceBookAcc() throws InterruptedException
{
	preCondition();
	pageScroll();
	String expected_url="https://www.facebook.com/nopCommerce";
	Set<String> childHandle = driver.getWindowHandles();
	System.out.println(childHandle);
	for (String str : childHandle) {
		driver.switchTo().window(str);
		String actual_url=driver.getCurrentUrl();
		Thread.sleep(2000);
		if (actual_url.equals(expected_url)) {
			
			driver.findElement(By.xpath("//span[text()='Create new account']")).click();
			Thread.sleep(5000);
		}
	}
	System.out.println("FaceBook Task Done");
	posCondition1();
	posCondition2();
}
public static void uTubeSearchBlog() throws InterruptedException
{
	preCondition();
	pageScroll();
	String expected_url="https://www.youtube.com/user/nopCommerce";
	 Set<String> childHandle = driver.getWindowHandles();
		System.out.println(childHandle);
		for (String str : childHandle) {
			driver.switchTo().window(str);
			String actual_url=driver.getCurrentUrl();
			Thread.sleep(2000);
			if (actual_url.equals(expected_url)) {
				
				WebElement yutSearch = driver.findElement(By.xpath("//form[@class='ytSearchboxComponentSearchForm']"));
				yutSearch.sendKeys("Hot Wheels Collection");
				yutSearch.click();
				Thread.sleep(5000);
			}
		}
		System.out.println("Utube Task  Done");
		posCondition1();
		posCondition2();
}


}
