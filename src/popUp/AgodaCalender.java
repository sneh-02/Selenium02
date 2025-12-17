package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AgodaCalender {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.agoda.com/en-in/?ds=HEDJZ%2FR2cDioyO2A#packages");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//span[contains='8']")).click();
	
	
}
}
