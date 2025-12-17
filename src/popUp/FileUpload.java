package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
public static void main(String[] args) {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.ilovepdf.com/pdf_to_word");
	WebElement selectPdffile = driver.findElement(By.xpath("//input[@type='file']"));
	selectPdffile.sendKeys("D:\\PersonalInfo\\Akshay Patil (1).pdf");
}
}
