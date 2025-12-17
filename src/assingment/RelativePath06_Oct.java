package assingment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativePath06_Oct {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver= new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	
	Thread.sleep(1000);
	
	driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	
	Thread.sleep(2000);
	
	WebElement price=driver.findElement(By.xpath("//a[text()='3rd Album']/../following-sibling::div/div/span"));
	System.out.println(price.getText());
	
	Thread.sleep(1000);
	
	WebElement price2=driver.findElement(By.xpath("//a[text()='Music 2']/../following-sibling::div/div/span"));
	System.out.println(price2.getText());
	
//	driver.findElement(By.xpath("(//input[text()='Music 2'])[2]")).click();
//	Thread.sleep(1000);
	WebElement price3=driver.findElement(By.xpath("(//a[text()='Music 2'])[2]/../../div[3]/div/span"));
	System.out.println(price3.getText());
	

	driver.close();
	
	
	
}
}
