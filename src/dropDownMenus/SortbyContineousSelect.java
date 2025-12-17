package dropDownMenus;

import java.util.List;

import org.checkerframework.common.reflection.qual.NewInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SortbyContineousSelect {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	driver.findElement(By.xpath("//ul[@class='top-menu']/li[5]/a")).click();
	Thread.sleep(2000);
	
	WebElement sortBy = driver.findElement(By.name("products-orderby"));
	
	Select sel=new Select(sortBy);
	int i=0;
	List<WebElement> menu = sel.getOptions();
		for (WebElement web : menu) {
			sortBy = driver.findElement(By.name("products-orderby"));
			sel=new Select(sortBy);
			
			sel.selectByIndex(i++);
			Thread.sleep(800);
		}
	
	
	Thread.sleep(2000);
	driver.close();
}
}
