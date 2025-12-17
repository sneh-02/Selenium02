package basics;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class URLVErify {
public static void main(String[] args) {
	String expected_url = "https://shoppersstack.com/women";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://shoppersstack.com/");
	driver.findElement(By.linkText("Women")).click();
     String actual_urlString=driver.getCurrentUrl();
	if (expected_url.equals(actual_urlString)) {
		System.out.println("Expectedpage");
	}
	driver.quit();

}
}
