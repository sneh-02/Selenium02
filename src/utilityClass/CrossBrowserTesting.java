package utilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

public class CrossBrowserTesting {
	public static WebDriver driver=null;
public static void differentEnvi() {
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
	InternetExplorerDriver driver=new InternetExplorerDriver();
	
	}
}
public static void main(String[] args) {
	differentEnvi();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.className("ico-register")).click();
	
}
}
