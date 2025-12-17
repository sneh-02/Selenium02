package dropDownMenus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("file:///C:/Users/Sneha/Downloads/demo.html");
	Thread.sleep(2000);
	WebElement singleSelect = driver.findElement(By.id("standard_cars"));
	Select s1=new Select(singleSelect);
	
	s1.selectByIndex(2);
//	s1.deselectByIndex(2);
	Thread.sleep(2000);
	s1.selectByVisibleText("Jaguar");
	Thread.sleep(2000);
	s1.selectByValue("vol");
	
	Thread.sleep(2000);
	
	driver.close();
	
	
}
}
