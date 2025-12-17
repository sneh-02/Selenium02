package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalenderPopUp {
public static void main(String[] args) throws InterruptedException {
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--disable-notifications");
	ChromeDriver driver=new ChromeDriver(options);
	driver.manage().window().maximize();
	driver.get("https://www.easemytrip.com/");
	driver.findElement(By.id("ddate")).click();
	Thread.sleep(2000);
	driver.findElement(By.id("07/11/2025")).click();
	Thread.sleep(2000);
	driver.findElement(By.id("divRtnCal")).click();
	Thread.sleep(2000);
//	driver.findElement(By.id("10/11/2025")).click();
//	Thread.sleep(2000);
	for(;;)
	{
		try {
			driver.findElement(By.id("fst_2_02/06/2026")).click();
			break;
			
		} catch (Exception e)
		{
			// TODO: handle exception
			driver.findElement(By.id("img2Nex")).click();
		}
		Thread.sleep(2000);
	}	
}
}
