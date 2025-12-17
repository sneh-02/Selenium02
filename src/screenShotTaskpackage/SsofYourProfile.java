package screenShotTaskpackage;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SsofYourProfile {
public static void main(String[] args) {
//	ChromeOptions options=new ChromeOptions();
//	options.addArguments("--disable-notifications");
	
	
	WebDriver driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.instagram.com/kavyaa._.110/");
	WebElement imgclass = driver.findElement(By.xpath("//canvas[@class='x1upo8f9 xpdipgo x87ps6o']"));
	File from = imgclass.getScreenshotAs(OutputType.FILE);
	 File to=new File("D:\\SeleniumScreenshot\\cat.jpg");
	
}
}
