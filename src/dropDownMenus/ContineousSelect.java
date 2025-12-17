package dropDownMenus;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ContineousSelect {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("file:///C:/Users/Sneha/Downloads/demo.html");
	Thread.sleep(800);
	WebElement singleSelect = driver.findElement(By.id("standard_cars"));
	Select s1=new Select(singleSelect);
	List<WebElement> cars = s1.getOptions();
	for (WebElement web : cars) {
		web.click();
		Thread.sleep(2000);
		
	}
	Thread.sleep(2000);
	driver.close();
}
}
