package utilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AddProduct  extends BaseClass{
public static void main(String[] args) throws Exception {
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
