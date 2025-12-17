package screenShotTaskpackage;

import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ShopperStackMen {
public static void main(String[] args) throws Exception {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://shoppersstack.com/");
	driver.findElement(By.id("men")).click();
    try {
		driver.findElement(By.xpath("//div[contains(@class,'MuiPaper-root')]"));
		System.out.println("Products are found and  TestCase pass");
		
	} catch (Exception e) {
		String name="ShopperStackMenss";
		LocalDateTime dateTime=LocalDateTime.now();
		String time=dateTime.toString().replace(":", "-");
		String filename=name+time;
		TakesScreenshot ts=(TakesScreenshot) driver;
		Thread.sleep(2000);
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to=new File("D:\\SeleniumScreenshot\\"+filename+".png");
		FileHandler.copy(from, to);
		driver.close();
		throw new Exception("Products not found & TestCase Failed");
		
		
	}	
    driver.close();
}
}
