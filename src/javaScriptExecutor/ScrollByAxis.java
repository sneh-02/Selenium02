package javaScriptExecutor;

import java.awt.Window;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollByAxis {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	JavascriptExecutor js=(JavascriptExecutor) driver;
//	js.executeScript("Window.scrollby(0,-800);");
	js.executeScript("Window.scrollTo(0,-200);");
	
	
	
}
}
