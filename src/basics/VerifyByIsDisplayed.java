package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByIsDisplayed {
public static void main(String[] args) throws Exception {
	ChromeDriver driver=new ChromeDriver();
			
			driver.manage().window().maximize();
			driver.navigate().to("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
			WebElement registerElement =driver.findElement(By.className("ico-register"));
			if (registerElement.isDisplayed()) {
				registerElement.click();
				System.out.println("Pass");
			}
			else {
				driver.close();
				throw new Exception("Register is not Displayed and TestCase fail");
			}
		driver.close()	;
}
}
