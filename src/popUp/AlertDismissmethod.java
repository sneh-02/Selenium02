package popUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import utilityClass.BaseClass;

public class AlertDismissmethod {
public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.automationtesting.in/Alerts.html");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
	Thread.sleep(500);
	driver.findElement(By.xpath("//div[@id='CancelTab']/button")).click();
	Thread.sleep(2000);
	Alert alt=driver.switchTo().alert();
	alt.dismiss();
	System.out.println("cancel");
	driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
	Thread.sleep(500);
	driver.findElement(By.xpath("//div[@class='tab-content']/div[3]/button")).click();
	Thread.sleep(2000);
	Alert al2=driver.switchTo().alert();
	al2.sendKeys("Heloo i am kavyaa agrawal");
	al2.accept();
	System.out.println("ok cancel");
}
}
