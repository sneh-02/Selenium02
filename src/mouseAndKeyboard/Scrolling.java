package mouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	Actions act=new Actions(driver);
	act.scrollByAmount(0, 200).perform();
	
//	WebElement headline = driver.findElement(By.xpath("//strong[text()='Featured products']"));
//	act.scrollToElement(headline).perform();
	
}
}
