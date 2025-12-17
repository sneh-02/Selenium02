package assingment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativePath_facebook_06Oct {
public static void main(String[] args) throws InterruptedException {
	
	ChromeDriver driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://www.facebook.com/");
	
	Thread.sleep(1000);
	
	driver.findElement(By.xpath("//a[contains(@id,'u_0_0_')]")).click();
	
	Thread.sleep(1000);
	
	driver.findElement(By.xpath("//div[contains(text(),'First name')]/following-sibling::input")).sendKeys("Kavyaa");
	
	Thread.sleep(1000);
	
    driver.findElement(By.xpath("//div[contains(text(),'Surname')]/following-sibling::input")).sendKeys("Agrawal");
	
	Thread.sleep(1000);
	
	driver.findElement(By.xpath("//div[text()='Date of birth']/following-sibling::div/span/span/select")).sendKeys("2");
	Thread.sleep(1000);
	driver.findElement(By.xpath("//div[text()='Date of birth']/following-sibling::div/span/span/select[2]")).sendKeys("jul");
	Thread.sleep(1000);
	driver.findElement(By.xpath("//div[text()='Date of birth']/following-sibling::div/span/span/select[3]")).sendKeys("2003");
	Thread.sleep(1000);
	
	driver.findElement(By.xpath("//label[text()='Female']//following-sibling::input")).click();
	driver.findElement(By.xpath("//div[text()='Mobile number or email address']//following-sibling::input")).sendKeys("9518323436");
	Thread.sleep(1000);

	driver.findElement(By.xpath("//div[text()='New password']/following-sibling::input")).sendKeys("kavya");
	Thread.sleep(1000);
	
	driver.close();
	
	
}
}
