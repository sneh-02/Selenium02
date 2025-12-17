package dropDownMenus;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassMethod {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("file:///C:/Users/Sneha/Downloads/demo.html");
	Thread.sleep(800);
	WebElement multipleSelect = driver.findElement(By.id("standard_cars"));
	Select s1=new Select(multipleSelect);
System.out.println(s1.isMultiple());
	List<WebElement> cars = s1.getOptions();
	System.out.println(s1.getOptions());
	s1.selectByValue("jgr");
	Thread.sleep(2000);
	s1.selectByVisibleText("Mini");
	Thread.sleep(2000);
	s1.selectByIndex(3);
	WebElement first=s1.getFirstSelectedOption();
	System.out.println("first data :"+first.getText());
}
}
