package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class StartupScript {
public static void main(String[] args) {
	//open the browser

	//	ChromeDriver driver=new chromedriver();
	
	WebDriver driver=new ChromeDriver();
    // maximize the browser
	driver.manage().window().maximize();
	// enter into dws
	driver.get("https://chromewebstore.google.com/");
	// close the browser
	driver.close();
	
}
}
