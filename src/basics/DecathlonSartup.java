package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DecathlonSartup {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver(); //open browser;
	
	driver.manage().window().maximize();  //maximize the browser
	
	driver.get("https://www.decathlon.in/"); // enter into decathlon
	
	
	driver.close();  //close the browser
	
}
}
