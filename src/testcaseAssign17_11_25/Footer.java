package testcaseAssign17_11_25;

import org.openqa.selenium.JavascriptExecutor;

import utilityClass.BaseClass;

public class Footer extends BaseClass{
public static void main(String[] args) throws InterruptedException {
	String expected_url="https://demowebshop.tricentis.com/";
	preCondition();
	String actual_url=driver.getCurrentUrl();
	if (expected_url.equals(actual_url)) {
		System.out.println("I am in my target page");
		System.out.println("Ready to perform actions");
		login();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
      }
}
}

