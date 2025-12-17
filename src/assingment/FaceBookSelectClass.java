package assingment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FaceBookSelectClass {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.navigate().to("https://www.facebook.com/");
	
    driver.findElement(By.xpath("//a[contains(@id,'u_0_0_')]")).click();
	
	Thread.sleep(1000);
   driver.findElement(By.xpath("//div[contains(text(),'First name')]/following-sibling::input")).sendKeys("Kavyaa");
	
	Thread.sleep(1000);
	
    driver.findElement(By.xpath("//div[contains(text(),'Surname')]/following-sibling::input")).sendKeys("Agrawal");
    Thread.sleep(2000);
    
//WebElement birthdayWrapper = driver.findElement(By.xpath("//a[contains(@id,'u_0_')]"));
//    Select s0=new Select(birthdayWrapper);
	Thread.sleep(1000);
    WebElement day = driver.findElement(By.id("day"));
   Select s1=new Select(day);
    s1.selectByIndex(1);
    
    Thread.sleep(3000);
    
    WebElement month = driver.findElement(By.id("month"));
    Select s2=new Select(month);
    s2.selectByIndex(6);
    Thread.sleep(2000);
    WebElement year = driver.findElement(By.id("year"));
    Select s3=new Select(year);
    s3.selectByValue("2003");
    
    Thread.sleep(2000);
    driver.findElement(By.xpath("//label[text()='Female']//following-sibling::input")).click();
	driver.findElement(By.xpath("//div[text()='Mobile number or email address']//following-sibling::input")).sendKeys("9518323436");
	Thread.sleep(1000);

	driver.findElement(By.xpath("//div[text()='New password']/following-sibling::input")).sendKeys("kavya");
	Thread.sleep(1000);
    
    driver.close();
    
    
	
}
}
