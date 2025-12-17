package TestCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import utilityClass.BaseClass;

public class HomePAge extends BaseClass {
public static void Serachfield() throws Exception
{
	String passed_data="Mobile";
	preCondition();
	login();
	WebElement field = driver.findElement(By.id("small-searchterms"));
	field.sendKeys(passed_data);
	String current_data = field.getAttribute("value") ;
	if(passed_data.equals(current_data))
	{
		System.out.println("Test case pass");
	}
	else {
		posCondition1();
		throw new Exception("Data is not found");
	}
	logout();
	Thread.sleep(2000);
	posCondition2();

}
public static void registerPlay() throws InterruptedException 
{
	preCondition();
	Thread.sleep(2000);
	login();
	try {
		driver.findElement(By.className("ico-register") );
		posCondition1();
		throw new Exception("");
	} catch (Exception e) {
	System.out.println("Register link is not visible!! Test Case Passed");
		
	}
	logout();
	posCondition1();
}
public static void AddProduct() throws Exception
{
	preCondition();
	Thread.sleep(2000);
	
	login();
	Thread.sleep(2000);
	
	driver.findElement(By.id("small-searchterms")).sendKeys("laptop");
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//input[@value='Search']")).click();
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
	System.out.println("added into cart");
	Thread.sleep(2000);
	
	driver.findElement(By.className("cart-label")).click();
	Thread.sleep(2000);
	
	
	WebElement product = driver.findElement(By.linkText("14.1-inch Laptop"));
	Thread.sleep(2000);
	
	if(product.isDisplayed()) {
		System.out.println("Product is added and test case is passed");
	}
	else {
		posCondition2();
		throw new Exception("Product is not added test case failed");
	}
	logout();
	Thread.sleep(2000);
	
	posCondition2();
}

}

