package dropDownMenus;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ContineousSelectInMultipleSelectDropdown {
public static void main(String[] args) throws Exception {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("file:///C:/Users/Sneha/Downloads/demo.html");
	Thread.sleep(800);
	WebElement multipleSelect = driver.findElement(By.id("standard_cars"));
	Select s1=new Select(multipleSelect);
	List<WebElement> cars = s1.getOptions();
	int i=0;
	for (WebElement web : cars) {
		s1.selectByIndex(i++);
		Thread.sleep(2000);
		
	}
	if (s1.isMultiple()) {
		s1.deselectAll();
		System.out.println("pass");
	}
	else {
		driver.close();
		throw new Exception("fail");
	}
	  driver.close();
}
}
