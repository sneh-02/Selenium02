package screenShotTaskpackage;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;


public class ScreenSHotsTask {
public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	
	TakesScreenshot ts=(TakesScreenshot)driver;
	File from = ts.getScreenshotAs(OutputType.FILE);
//	byte[] bytes = ts.getScreenshotAs(OutputType.BYTES);
//	String ss = ts.getScreenshotAs(OutputType.BASE64);
	File to=new File("D:\\SeleniumScreenshot\\dwsHomePAgeSS.png");
    FileHandler.copy(from, to);
  
}
}
