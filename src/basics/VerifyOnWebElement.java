package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyOnWebElement {
public static void main(String[] args) throws Exception {
	
	ChromeDriver driver =new  ChromeDriver();
	
	driver.manage().window().maximize();
	
//	driver.get("https://demowebshop.tricentis.com/");
	
	driver.navigate().to("https://demowebshop.tricentis.com/");
	
	Thread.sleep(2000);
	
	WebElement excellent=driver.findElement(By.id("pollanswers-1"));
	if (excellent.isDisplayed()) {
		System.out.println("Excellent Radio button is enabled");
		excellent.click();
		System.out.println("Pass");
	}
	else {
		driver.close();
		throw new Exception("Excellent radio button is not enabled and TestScript fail");
	}
	driver.close();		
}
}
