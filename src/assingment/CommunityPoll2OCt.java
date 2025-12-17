package assingment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CommunityPoll2OCt {
public static void main(String[] args) throws InterruptedException
{
	 WebDriver driver =new ChromeDriver();
	 driver.manage().window().maximize();
	 
	 driver.get("https://demowebshop.tricentis.com/");
	 
	String poll= driver.findElement(By.cssSelector(".poll-options")).getText();
	 System.out.println(poll);
	 Thread.sleep(2000);
	 
	 driver.close();
	 
}
}
