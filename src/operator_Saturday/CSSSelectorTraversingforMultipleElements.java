package operator_Saturday;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CSSSelectorTraversingforMultipleElements {
public static void main(String[] args) throws InterruptedException {
	ChromeOptions opt = new ChromeOptions();
	opt.addArguments("--headless");
	ChromeDriver driver = new ChromeDriver(opt);
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	List<WebElement> element = driver.findElements(By.cssSelector("div[class=\"column follow-us\"]>ul>li>a"));
	for (WebElement ele : element) {
		System.out.println(ele.getText());
	}
	Thread.sleep(2000);
	driver.close();

}
}
