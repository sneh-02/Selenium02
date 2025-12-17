package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AnchorTagLocator {
	public static void main(String[] args) throws InterruptedException {
	 
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		
//		driver.findElement(By.tagName("a")).click(); // here multiple  anchor tags there so if the class name is given then use class name and if tag name then use tag name 
		
//	     driver.findElement(By.className("ico-register")).click();
//		driver.findElement(By.className("ico-login")).click();

		Thread.sleep(5000);
		driver.close();
	 
}
}
