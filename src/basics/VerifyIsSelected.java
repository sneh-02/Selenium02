package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyIsSelected {
public static void main(String[] args) throws Exception {
ChromeDriver driver =new  ChromeDriver();
	
	driver.manage().window().maximize();
	
//	driver.get("https://demowebshop.tricentis.com/");
	
	driver.navigate().to("https://demowebshop.tricentis.com/");
	
	Thread.sleep(2000);
	
	WebElement excellent=driver.findElement(By.id("pollanswers-1"));
//	excellent.click();  //if it is clicked then button is selected  
	if (excellent.isSelected()) {
		System.out.println("Excellent Radio button is selected");
		
		System.out.println("Pass");
	}
	else {
		driver.close();
		throw new Exception("Excellent radio button is not selected  and TestScript fail");
	}
	driver.close();	
}
}
