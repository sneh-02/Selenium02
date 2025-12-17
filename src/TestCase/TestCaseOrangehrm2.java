package TestCase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCaseOrangehrm2 {
public static void main(String[] args) throws Exception {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	WebElement usernameTextField = driver.findElement(By.name("username"));
	usernameTextField.sendKeys("Admin");
	WebElement passwordTextField = driver.findElement(By.name("password"));
	passwordTextField.sendKeys("admin123");
	driver.findElement(By.cssSelector("button[type='submit']")).click();
	driver.findElement(By.cssSelector("input[placeholder='Search']")).sendKeys("Admin");
	WebElement admin = driver.findElement(By.xpath("//span[text()='Admin']"));
	if (admin.isDisplayed()) {
		System.out.println("Admin is displayed");
	}
	else {
		throw new Exception("Element not displayed test case failed!!!!");
		
	}
driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
	driver.findElement(By.xpath("//ul[@class='oxd-dropdown-menu']/li[4]/a")).click();
//		driver.findElement(By.xpath("//a[text()='Logout']")).click();
	driver.quit();
}
}
