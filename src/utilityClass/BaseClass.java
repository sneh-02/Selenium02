package utilityClass;

import java.security.PublicKey;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BaseClass {
	public static WebDriver driver =null;
public static void preCondition() throws InterruptedException
{ 
	String browser =PreConditionClass.browser;
	if (browser.equals("chrome")) {
		 driver=new ChromeDriver();
	}
	else if (browser.equalsIgnoreCase("edge")) {
		 driver=new EdgeDriver();
	}
	else if (browser.equalsIgnoreCase("firefox")) {
		 driver=new FirefoxDriver();
	}
	
	else if (browser.equalsIgnoreCase("safari")) {
		 driver=new SafariDriver();
	}
	else if (browser.equalsIgnoreCase("internetExplorer")) {
     driver=new InternetExplorerDriver();
	
	}
	else {
		driver=new ChromeDriver();
	}
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
}
public static void login() throws InterruptedException
{
	driver.findElement(By.className("ico-login")).click();;
	driver.findElement(By.id("Email")).sendKeys("snehgavali99@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("sneh99");
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	Thread.sleep(2000);
	
	System.out.println("Login succesful");
}
public static void logout()
{
	driver.findElement(By.linkText("Log out")).click();
}
public static void posCondition1()
{
	driver.close();
}
public static void posCondition2()
{
	driver.quit();
}
}
