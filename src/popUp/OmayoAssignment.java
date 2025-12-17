package popUp;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class OmayoAssignment {
public static void main(String[] args) {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://omayo.blogspot.com/");
//	Thread.sleep(10000);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(11));
	String delayedTxt = driver.findElement(By.id("delayedText")).getText();
//	Thread.sleep(1000);
	System.out.println("delay text: "+delayedTxt);
	driver.navigate().refresh();
//	Thread.sleep(2000);
	driver.findElement(By.id("timerButton")).click();
//	Thread.sleep(2000);
	Alert alt = driver.switchTo().alert();
	alt.accept();
	driver.close();
}
}
