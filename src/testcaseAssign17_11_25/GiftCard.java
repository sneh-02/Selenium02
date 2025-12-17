package testcaseAssign17_11_25;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import utilityClass.BaseClass;
//import utilityClass.CrossBrowserTesting;

public class GiftCard extends BaseClass {
public static void main(String[] args) throws InterruptedException {
	
	String expected_url="https://demowebshop.tricentis.com/";
	preCondition();
	String actual_url=driver.getCurrentUrl();
	if (expected_url.equals(actual_url)) {
		System.out.println("I am in my target page");
		System.out.println("Ready to perform actions");
		login();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement ref = driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']"));
		js.executeScript("arguments[0].scrollIntoView(false);",ref);
		WebElement giftcard = driver.findElement(By.xpath("//a[text()='$25 Virtual Gift Card']"));
		js.executeScript("arguments[0].click();", giftcard);
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Kavyaa");
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("kavyaagarwal11@gmail.com");
		driver.findElement(By.id("giftcard_2_Message")).sendKeys("Hello this is small token of love");
		WebElement qut = driver.findElement(By.id("addtocart_2_EnteredQuantity"));
		qut.clear();
		qut.sendKeys("2");
		driver.findElement(By.id("add-to-cart-button-2")).click();
		driver.findElement(By.className("ico-cart")).click();
		WebElement cart_element = driver.findElement(By.linkText("$25 Virtual Gift Card"));
		if (cart_element.isDisplayed()) {
			System.out.println("GiftCard Added Successfully into Cart!!");
		}
		else {
			System.out.println("GiftCard  is not added into cart");
		}
	}
	
	else {
		System.out.println("I am not in my targeted page");
		System.out.println("I am getting Defects");
	}
	posCondition1();
	posCondition2();
	
	
}
}
