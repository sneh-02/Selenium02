package screenShotTaskpackage;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.WebElement;

public class WebElements {
public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	
	WebElement cardElement = driver.findElement(By.xpath("//img[@alt='Picture of $25 Virtual Gift Card']"));
 File from = cardElement.getScreenshotAs(OutputType.FILE);
 File to=new File("D:\\SeleniumScreenshot\\giftcard.jpg");
 FileHandler.copy(from, to);

}
}
