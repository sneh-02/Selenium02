package assingment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demo.automationtesting.in/Register.html");
	driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Kavyaa");
	driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Agrawal");
	driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Opposite to kamat mess,gokhalenagar,pune");
	driver.findElement(By.xpath("//input[@type='email']")).sendKeys("snehgavali11@gmail.com");
	driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("9075415038");
	driver.findElement(By.xpath("//input[@value='FeMale']"));
	driver.findElement(By.id("checkbox2")).click();
	
	WebElement language = driver.findElement(By.id("msdd"));
	Select s2=new Select(language);
	s2.selectByVisibleText("English");
	
	WebElement skills = driver.findElement(By.id("Skills"));
	Select s1=new Select(skills);
	s1.selectByVisibleText("Java");
	
	WebElement country = driver.findElement(By.id("country"));
	Select s3=new Select(country);
	s3.selectByValue("India");
	
 	WebElement year = driver.findElement(By.id("yearbox"));
 	Select s5=new Select(year);
 	s5.selectByValue("2003");
 	
 	WebElement month = driver.findElement(By.xpath("//select[@placeholder='Month']"));
 	Select s6=new Select(month);
 	s6.selectByValue("July");
 	
 	WebElement day = driver.findElement(By.id("daybox"));
 	Select s7=new Select(day);
 	s7.selectByVisibleText("2");
 	
 	driver.findElement(By.id("firstpassword")).sendKeys("kaavyaa@07");
 	
 	driver.findElement(By.id("secondpassword")).sendKeys("kaavyaa@07");
 	driver.findElement(By.id("submitbtn")).click();
	
}
}
