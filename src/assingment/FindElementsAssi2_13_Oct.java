package assingment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import graphql.org.antlr.v4.runtime.tree.xpath.XPath;

public class FindElementsAssi2_13_Oct {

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
////		String maxPrice=price.get(0).getText();
//		 String maxPrice = price.get(0).getText();
////		int current_index=0;
//		for (WebElement web : price) {
//			String pp = web.getText();
//			if (pp.compareTo(maxPrice)>0) {
//				maxPrice=pp;
//				
//			}
////			current_index++;
//		}
//		
//		int index=price.indexOf(maxPrice);
//		System.out.println(index);
//		
//		System.out.println("price"+maxPrice);
////		System.out.println("index"+current_index);
//		
////		List<WebElement> removeElement = driver.findElements(By.xpath("//td[@class='remove-from-cart']/input"));
////		removeElement.get(current_index).click();
////		Thread.sleep(2000);
////		driver.findElement(By.name("updatecart")).click();
	driver.close();
		
		
}
}
