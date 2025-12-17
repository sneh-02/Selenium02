package actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleCLickAlert {
	public static void main(String[] args) throws InterruptedException {
		
		String expected_url="https://demo.guru99.com/test/simple_context_menu.html";
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	Thread.sleep(2000);
	String actual_url=driver.getCurrentUrl();
	System.out.println("Current Url :"+actual_url);
	Thread.sleep(1000);
	
	if (expected_url.equals(actual_url)) {
		System.out.println("I am in my target page");
		System.out.println("Ready to perform actions");
		Actions act=new Actions(driver);
		WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		act.doubleClick(doubleclick).perform();
		System.out.println("Double Click performed");
		Thread.sleep(2000);
	}
	
	else {
		System.out.println("I am not in my targeted page");
		System.out.println("I am getting Defects");
	}
	
	driver.quit();
}
}
