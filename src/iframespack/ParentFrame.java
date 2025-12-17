package iframespack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParentFrame {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demo.automationtesting.in/Frames.html");
	driver.switchTo().frame(0);
//	driver.switchTo().frame("singleframe");
	WebElement ele = driver.findElement(By.xpath("//input[@type='text']"));
	ele.sendKeys("Kavyaa");
	driver.switchTo().parentFrame();
	
	driver.findElement(By.xpath("//nav[@class='navbar navbar-inverse']/div/div[2]/ul/li/a")).click();
	

}
}
