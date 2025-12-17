package optionChrom_friday;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Incognito {
public static void main(String[] args) throws InterruptedException {
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--incognito");
	
	ChromeDriver driver=new ChromeDriver(options);
	driver.manage().window().maximize();
	driver.get("https://yesmovies.com.co/");
	Thread.sleep(2000);
	driver.quit();
	
	
}
}
