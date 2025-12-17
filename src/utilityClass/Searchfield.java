package utilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import utilityClass.BaseClass;

public class Searchfield extends BaseClass {
	public static void main(String[] args) throws Exception {
		
		String passed_data="Mobile";
		preCondition();
		login();
		WebElement field = driver.findElement(By.id("small-searchterms"));
		field.sendKeys(passed_data);
		String current_data = field.getAttribute("value") ;
		if(passed_data.equals(current_data))
		{
			System.out.println("Test case pass");
		}
		else {
			posCondition1();
			throw new Exception("Data is not found");
		}
		logout();
		Thread.sleep(2000);
		posCondition2();
		
	}

}