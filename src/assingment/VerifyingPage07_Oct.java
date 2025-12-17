package assingment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyingPage07_Oct {
public static void main(String[] args) throws InterruptedException {
	
	ChromeDriver driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	
	driver.findElement(By.xpath("//a[@class='ico-login']")).click();
	
	Thread.sleep(1000);
	driver.findElement(By.xpath("//label[contains(text(),'Email:')]/following-sibling::input")).sendKeys("agrawalKavyaa11@gmail.com");
	Thread.sleep(500);
	driver.findElement(By.xpath("//label[contains(text(),'Password:')]/following-sibling::input")).sendKeys("kavyaa@123");
	Thread.sleep(500);
	driver.findElement(By.xpath("//label[contains(text(),'Remember me?')]//preceding-sibling::input")).click();
	Thread.sleep(500);
	
	driver.findElement(By.xpath("//input[@value='Log in']")).click();
	Thread.sleep(4000);
	
	driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
	Thread.sleep(4000);
	
	driver.findElement(By.xpath("//label[contains(text(),'Processor')]/../../..//following-sibling::input")).click();
	Thread.sleep(4000);
	
	driver.findElement(By.xpath("//label[contains(text(),'RAM')]/..//following-sibling::dd/ul/li/input")).click();
	Thread.sleep(4000);
	
	driver.findElement(By.xpath("//input[@id='addtocart_72_EnteredQuantity']")).clear();
	Thread.sleep(4000);
	
	driver.findElement(By.xpath("//input[@id='addtocart_72_EnteredQuantity']")).sendKeys("2");
	Thread.sleep(4000);
	
	driver.findElement(By.xpath("//input[@id='add-to-cart-button-72']")).click();
	Thread.sleep(4000);
	
	driver.findElement(By.xpath("//span[@class='cart-label']")).click();
	Thread.sleep(4000);
	
	
	
	
	
	driver.close();
	
	
	
}
}
