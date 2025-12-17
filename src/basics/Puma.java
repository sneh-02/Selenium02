package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class Puma {
public static void main(String[] args) {
	
//	WebDriver driver= new InternetExplorerDriver();
	ChromeDriver driver =new ChromeDriver();
	
	driver.manage().window().maximize();
	
	
	driver.get("https://in.puma.com/in/en?utm_source=GGL-SEA&utm_medium=BS&utm_campaign=BS_GGL_SEA_IN_STAG_agency_1000067495857508873&gad_source=1&gad_campaignid=22200704844&gbraid=0AAAAADiCiZfp0dTCxXXiJo6kxTRS1Y5nE&gclid=CjwKCAjw89jGBhB0EiwA2o1On61D84T15Np882R7VELYnD9cFjrljlY6xE82jiNJb44uKwsY-FXfmhoC5AAQAvD_BwE");
     driver.close();
}
}
