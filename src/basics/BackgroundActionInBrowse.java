package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BackgroundActionInBrowse {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless");
		System.out.println("Open the browser");
		Thread.sleep(1000);
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://yesmovies-to.to/");
		 WebElement element = driver.findElement(By.xpath("//a[@rel='nofollow']"));
		 System.out.println("Text from browser : "+element.getText());
		Thread.sleep(2000);
		System.out.println("Close the browser");
		Thread.sleep(2000);
		driver.close();
	}
}
