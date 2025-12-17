package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	
	driver.manage().window().maximize();
	
	Thread.sleep(2000);
	
	driver.get("https://www.facebook.com/");
	
//	driver.findElement(By.id("u_0_0_Rx")).click();
//	driver.findElement(By.className("_6ltg")).click();
//	driver.findElement(By.linkText("Create new account")).click();
	driver.findElement(By.partialLinkText("Create new")).click();
	
	Thread.sleep(5000);
	
	driver.close();
}
}
