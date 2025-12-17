package operator_Saturday;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class XPathByusingNotOperator {
public static void main(String[] args) throws InterruptedException {
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--headless");
	ChromeDriver driver = new ChromeDriver(options);
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	List<WebElement> element = driver.findElements(By.xpath("//a[@target=\"_blank\" and not(text()=\"Twitter\")]"));
	for (WebElement ele : element) {
		System.out.println(ele.getText());
	}
	Thread.sleep(2000);
	driver.close();

}
}
