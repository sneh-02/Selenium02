package assingment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import basics.Navigate;

public class FindElements13_Oct {
public static void main(String[] args) throws InterruptedException {
	String rss_urlString="https://demowebshop.tricentis.com/news/rss/1";
	ChromeDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	 driver.navigate().to("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	
	List<WebElement> social_Links = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
	for (WebElement web : social_Links) {
		String actual_url=driver.getCurrentUrl();
		if (actual_url.equals(rss_urlString)) {
			driver.navigate().back();
		}
			web.click();
			Thread.sleep(2000);
		

	}
	
	driver.quit();
}

}
