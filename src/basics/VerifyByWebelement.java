package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByWebelement {
public static void main(String[] args) throws Exception {
	
	ChromeDriver driver=new ChromeDriver();
	
     driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	try {
	driver.findElement(By.xpath("//strong[text()='Community poll']"));
		System.out.println("Pass");
	} catch (Exception e) {
		// TODO: handle exception
		driver.close();
		throw new Exception("fail");
	}
	
	driver.close();
	
	
	
	
	
	
}
}
