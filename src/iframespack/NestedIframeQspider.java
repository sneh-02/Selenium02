package iframespack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class NestedIframeQspider {
	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		driver.findElement(By.linkText("Nested iframe")).click();
		driver.switchTo().frame(0);
	
		
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Admin@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Admin@123");
		driver.findElement(By.xpath("//input[@id='confirm-password']")).sendKeys("Admin@123");
		driver.findElement(By.xpath("//button[@id='submitButton']")).click();
	}
}
