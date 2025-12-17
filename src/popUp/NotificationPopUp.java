package popUp;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NotificationPopUp {
public static void main(String[] args) throws InterruptedException, AWTException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.easemytrip.com/");
	
	Thread.sleep(2000);
	Robot rob = new Robot();
	rob.keyPress(KeyEvent.VK_TAB);
	Thread.sleep(2000);
	rob.keyPress(KeyEvent.VK_TAB);
	Thread.sleep(2000);
	rob.keyPress(KeyEvent.VK_TAB);
	Thread.sleep(2000);
	rob.keyPress(KeyEvent.VK_ENTER);
	Thread.sleep(2000);
	
	rob.keyRelease(KeyEvent.VK_TAB);
	rob.keyRelease(KeyEvent.VK_ENTER);
	Thread.sleep(3000);
	
	
	
	driver.close();
	
	

	}
}
