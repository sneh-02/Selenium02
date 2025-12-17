package popUp;

import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBusCalender {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.redbus.com/");
	Thread.sleep(2000);
	driver.findElement(By.id("src")).sendKeys("Pune");
	Thread.sleep(2000);
	driver.findElement(By.id("dest")).sendKeys("Kolhapur");
	Thread.sleep(2000);
	driver.findElement(By.id("date-box")).click();
	Thread.sleep(2000);
	LocalDate today=LocalDate.now();
	
	
//	LocalDate futureDate=today.plusDays(3);
//	System.out.println(futureDate);
	System.out.println();
//	driver.findElement(By.xpath("//span[text()='8']")).click();
	
	Thread.sleep(1000);
	
	
}
}
