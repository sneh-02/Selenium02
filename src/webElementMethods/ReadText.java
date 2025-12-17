package webElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadText {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	
	Thread.sleep(1000);
	
	driver.get("https://demowebshop.tricentis.com/");
	
	Thread.sleep(1000);
	WebElement cart=driver.findElement(By.className("ico-cart"));
	
	System.out.println(cart.getText());
	
	String poll=driver.findElement(By.linkText("Community poll")).getText();
	System.out.println(poll);
	Thread.sleep(3000);
	driver.close();
			
	
	
	
}
}
