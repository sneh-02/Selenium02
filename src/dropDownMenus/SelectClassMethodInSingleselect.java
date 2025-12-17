package dropDownMenus;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassMethodInSingleselect {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("file:///C:/Users/Sneha/Downloads/demo.html");
	Thread.sleep(2000);
	WebElement singleSelect = driver.findElement(By.id("standard_cars"));
	Select sel=new Select(singleSelect);
	Thread.sleep(2000);
	sel.selectByVisibleText("Mini");
	Thread.sleep(2000);
	sel.selectByIndex(3);
	sel.selectByVisibleText("Mini");
	Thread.sleep(2000);
	
	WebElement first=sel.getFirstSelectedOption();
	System.out.println("first data :"+first.getText());
	driver.close();
	
	
}
}
