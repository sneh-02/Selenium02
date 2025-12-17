package utilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class RegisterLink extends BaseClass {
public static void main(String[] args) throws Exception {
	preCondition();
	Thread.sleep(2000);
	
//	login();
//	Thread.sleep(2000);
	
	WebElement registerLink = driver.findElement(By.className("ico-register"));

	if (registerLink.isDisplayed()) {
		System.out.println("Test case pass - Register link is displayed on the homepage");
	} else {
		posCondition1();
		throw new Exception("Test case fail - Register link is not displayed on the homepage");
	}
	
	login();
	Thread.sleep(2000);
	
	logout();
	Thread.sleep(2000);
	
	posCondition2();
}
}
