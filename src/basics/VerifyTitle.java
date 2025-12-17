package basics;

import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyTitle {
public static void main(String[] args) throws Exception {
	
	
    String expected_title="Demo Web Shop";
	
	ChromeDriver driver= new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	String actual_title=driver.getTitle();
	
	System.out.println("Current Title"+expected_title);
	
	if (expected_title.equals(actual_title)) {
		System.out.println("I m in may targeted Title");
	}
	else {
		System.out.println("i am not in my targeted url");
		driver.close();
		throw new Exception("i am in defect");
	}
	driver.close();
}
}
