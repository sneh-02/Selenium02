package basics;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativePath {
public static void main(String[] args) throws InterruptedException {
	
	ChromeDriver driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	
//	Thread.sleep(1000);
//	//xpath by attribute
//	
//	driver.findElement(By.xpath("//label[@for='pollanswers-1']")).click();
//	Thread.sleep(1000);
//	
//	// xpath by text function
//	
//	 WebElement poll=driver.findElement(By.xpath("//strong[text()='Community poll']"));
//	 System.out.println(poll.getText());
//	Thread.sleep(1000);
//	
//	//Xpath with contains by using text() functions
//	
//	driver.findElement(By.xpath("//a[contains(text(),'Apparel & Shoes')]")).click();
//	Thread.sleep(1000);
//			
//	//Xpath with contains by using attribute functions
//	
//	driver.findElement(By.xpath("//a[contains(@id,'u_0_0_')]")).click();
//	
//	Thread.sleep(1000);
	
	//Xpath with  by group of index 
	driver.findElement(By.xpath("(//input[@name='pollanswers-1'])[4]")).click();
	Thread.sleep(1000);
	
	
	//xpath by independent and dependent xpath
	
	 WebElement pricElement=driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']/../../div[3]/div/span"));
	 System.out.println(pricElement.getText());
	Thread.sleep(2000);
	
//	tehre are the 2 ways to do sibling traversing 1)following-sibling::tagname
	
	//2)preceding-sibling::tagname
	
	WebElement pric=driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']/../following-sibling::div/div/span"));
	System.out.println(pric.getText());
	
	
	
	driver.close();
	
	
}
}
