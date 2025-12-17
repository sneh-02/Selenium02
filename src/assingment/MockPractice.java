package assingment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class MockPractice {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver  driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	
	
//	driver.findElement(By.tagName("a")).click();
//	Thread.sleep(3000);
	
	
	driver.findElement(By.linkText("Log in")).click();
	
	Thread.sleep(1000);
	
//	driver.findElement(By.cssSelector("a[class='ico-register']")).click();
//	Thread.sleep(2000);
	
	driver.findElement(By.cssSelector(".ico-register")).click();
	
	driver.findElement(By.xpath("//a[contains(text(),'Electronics')]")).click();
	Thread.sleep(1000);
	
	
	driver.close();
}
}
