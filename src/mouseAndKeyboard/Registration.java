package mouseAndKeyboard;

import java.util.Iterator;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Registration {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	Actions act=new Actions(driver);
	act.keyDown(Keys.TAB).perform();
	Thread.sleep(2000);
	act.keyDown(Keys.TAB).perform();
	Thread.sleep(2000);
	act.keyDown(Keys.ENTER).perform();
	Thread.sleep(2000);
	act.keyDown(Keys.ENTER).perform();
	for(int i=1;i<=25;i++) {
		act.keyDown(Keys.TAB).perform();
		Thread.sleep(500);
	}
	act.keyDown(Keys.ARROW_LEFT).perform();
	act.keyDown(Keys.TAB).sendKeys("Kavyaa").perform();
	act.keyDown(Keys.TAB).sendKeys("Gavali").perform();
	act.keyDown(Keys.TAB).sendKeys("kavyaagrawal22@gmail.com").perform();
	act.keyDown(Keys.TAB).sendKeys("Kavyaa").perform();
	act.keyDown(Keys.TAB).sendKeys("Kavyaa").perform();
	act.keyDown(Keys.TAB).perform();
	act.keyDown(Keys.ENTER).perform();
}
}
