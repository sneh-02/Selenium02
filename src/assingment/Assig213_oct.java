package assingment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assig213_oct {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://demowebshop.tricentis.com/");
	driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	
	Thread.sleep(2000);
	List<WebElement> addToCart = driver.findElements(By.xpath("//div[@class='add-info']/div[2]/input"));
	for (WebElement web : addToCart) {
		web.click();
		Thread.sleep(2000);
	}
	driver.findElement(By.xpath("//li[@id='topcartlink']/a/span")).click();
	Thread.sleep(2000);
	List<WebElement> price = driver.findElements(By.xpath("//tbody/tr[@class=\"cart-item-row\"]/td[4]/span[2]"));
	
	List<Double> prices=new ArrayList<>();
	
	for (WebElement web : price) {
	String getPrice = web.getText();	
	prices.add(Double.parseDouble(getPrice));
		
	}
	double highpp=Collections.max(prices);
	int index=prices.indexOf(highpp);
	
	System.out.println("Prices"+prices);
	System.out.println(index);
	System.out.println(highpp);
	
	List<WebElement> removeElement = driver.findElements(By.xpath("//td[@class='remove-from-cart']/input"));
	removeElement.get(index).click();
	driver.findElement(By.name("updatecart")).click();
	Thread.sleep(3000);
	driver.close();
}
}
