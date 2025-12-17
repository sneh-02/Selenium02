package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Naykaa {
public static void main(String[] args) {
	WebDriver driver= new ChromeDriver(); //open browser
	
	driver.manage().window().maximize(); //maximize the browser
	
	driver.get("https://www.nykaafashion.com/?utm_content=ads&utm_source=GooglePaid&utm_medium=PLA&utm_campaign=PerformanceMax_Both_NCA_TopTier&gad_source=1&gad_campaignid=21717008331&gbraid=0AAAAAC968R0EJyb9LZrMcJG8B7ozKEleH&gclid=CjwKCAjw89jGBhB0EiwA2o1On6OJulgxq0i-8F01ANs0cNbFPnxKkaQH2FLH4JgRc2NfXW4hgqMJcxoCboEQAvD_BwE");
	
	driver.quit();
}
}
