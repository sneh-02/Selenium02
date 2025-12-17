package assingment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GiftCard02_OCT {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	 driver.manage().window().maximize();
	 
	 driver.get("https://demowebshop.tricentis.com/");
	 driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
	 Thread.sleep(2000);
//	 driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("vanshita");
	 driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("vanshu");
	 Thread.sleep(1000);
	 driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("snehgavali11@gmail.com");
	 Thread.sleep(1000);
	 driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("sneh");
	 Thread.sleep(1000);
	 driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("akshay3000ap@gmail.com");
	 Thread.sleep(1000);
	 driver.findElement(By.id("giftcard_2_Message")).sendKeys("Hello my dear friend vanshita!!! i am sending u gift card for diwali !! happy diwali");
	 
	 driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
	 Thread.sleep(1000);
	 driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
	 Thread.sleep(1000);

	 driver.findElement(By.cssSelector("input[value='Add to cart']")).click();
	 driver.findElement(By.className("ico-cart")).click();
	 
	 Thread.sleep(3000);
	 driver.findElement(By.cssSelector("input[type='checkbox']")).click();
	 Thread.sleep(2000);
	 driver.findElement(By.cssSelector("input[name='updatecart']")).click();
	 Thread.sleep(2000);
	 
	
	 Thread.sleep(3000);
	 driver.close();
}
}
