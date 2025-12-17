package basics;

import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByUrl {
public static void main(String[] args) throws InterruptedException {
	
	String expected_url="https://demowebshop.tricentis.com/";
	
	ChromeDriver driver= new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	
	String actual_url=driver.getCurrentUrl();
	
	System.out.println("Current Url :"+actual_url);
	Thread.sleep(1000);
	
	if (expected_url.equals(actual_url)) {
		System.out.println("I am in my target page");
		System.out.println("Ready to perform actions");
	}
	
	else {
		System.out.println("I am not in my targeted page");
		System.out.println("I am getting Defects");
	}
	
	
	driver.close();
}
}
