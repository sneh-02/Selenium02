package assingment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHrm {
public static void main(String[] args) throws Exception {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(5000);
	String a = "admin";
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	Thread.sleep(2000);
	WebElement e1 = driver.findElement(By.xpath("//input[@placeholder='Search']"));
	WebElement e2 = driver.findElement(By.className("oxd-main-menu-item"));
	e1.sendKeys(a);
	Thread.sleep(2000);
	if(e2.isDisplayed()){
		System.out.println("Successfull");
	}
	else {
	 throw new Exception("fail");
	}
	Thread.sleep(2000);
	driver.findElement(By.className("oxd-userdropdown-name")).click();
	Thread.sleep(2000);
	driver.findElement(By.className("oxd-userdropdown-link")).click();
	Thread.sleep(2000);
	driver.close();

}
}




























//driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
//driver.findElement(By.xpath("//button[@type='submit']")).click();
//driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("Admin");