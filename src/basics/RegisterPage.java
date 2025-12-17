package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterPage {
	public static void main(String[] args) throws  InterruptedException {
	WebDriver driver = new  ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	
	Thread.sleep(5000);
	driver.findElement(By.className("ico-register")).click();
	
	driver.findElement(By.id("gender-female")).click();
	
	driver.findElement(By.id("FirstName")).sendKeys("Sneh");
	driver.findElement(By.name("LastName")).sendKeys("Gavali");
	
	driver.findElement(By.id("Email")).sendKeys("snehgavali11@gmail.com");
	
	driver.findElement(By.name("Password")).sendKeys("eddddsaa");
	driver.findElement(By.id("ConfirmPassword")).sendKeys("eddddsaa");
	
	driver.findElement(By.id("register-button")).click();
	
	Thread.sleep(2000);
	
	driver.quit();
	
	
}
}
