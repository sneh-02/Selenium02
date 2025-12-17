package assingment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import utilityClass.BaseClass;

public class BatchExecutionMultipleCases  extends BaseClass{

	static String rss_url = "https://demowebshop.tricentis.com/news/rss/1";
	
	public static void addVirtualGiftCard() throws InterruptedException {
	    preCondition();
	    Thread.sleep(2000);
	    login();

	    // Go to homepage after login so Gift Cards link is visible
	    driver.get("https://demowebshop.tricentis.com/");
	    Thread.sleep(2000);

	    // Open Gift Card
	    driver.findElement(By.linkText("Gift Cards")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.linkText("$25 Virtual Gift Card")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Raju");
	    driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("raju01@gmail.com");
	    driver.findElement(By.id("giftcard_2_Message")).sendKeys("Heyyyy");
	    Thread.sleep(2000);
	    driver.findElement(By.className("qty-input")).clear();
	    Thread.sleep(2000);
	    driver.findElement(By.className("qty-input")).sendKeys("2");
	    Thread.sleep(2000);
	    driver.findElement(By.id("add-to-cart-button-2")).click();
	    System.out.println("Product added to the cart");
	    Thread.sleep(2000);
	    driver.findElement(By.linkText("Shopping cart")).click();
	    Thread.sleep(2000);
	    driver.findElement(By.name("removefromcart")).click();
	    System.out.println("Product removed from the cart");
	    Thread.sleep(2000);
	    logout();
	    Thread.sleep(2000);
	    posCondition1();
	    System.out.println("Test case 1 - Passed");
	}
	
	public static void footerLinks() throws InterruptedException {
		preCondition();
		Thread.sleep(2000);
		login();
		Thread.sleep(2000);
        List<WebElement> footer_links = driver.findElements(By.xpath("//div[@class='footer-menu-wrapper']/div[4]/ul/li/a"));
        for (WebElement links : footer_links) { //click on links using for each loop
			String actual_url = driver.getCurrentUrl();
			if(actual_url.equals(rss_url)){
			driver.navigate().back();
			}
			links.click();
			Thread.sleep(2000);
		}
        System.out.println("Successfully opened all the footer links");
		logout();
		posCondition2();
		System.out.println("Test case 2 - Passed");
	}
	
	public static void removeHighestPricedProduct() throws InterruptedException {
	    // Step 1: Launch browser and login
	    preCondition();
	    Thread.sleep(2000);
	    login();

	    // Step 2: Go to 'Books' section (or any category)
	    driver.findElement(By.xpath("//ul[@class='top-menu']/li[5]/a")).click();
	    Thread.sleep(2000);

	    // Step 3: Add all displayed products to the cart
	    List<WebElement> addToCartButtons = driver.findElements(By.xpath("//input[@value='Add to cart']"));
	    for (WebElement button : addToCartButtons) {
	        button.click();
	        Thread.sleep(1500);
	    }

	    // Step 4: Open the Shopping cart
	    driver.findElement(By.linkText("Shopping cart")).click();
	    Thread.sleep(2000);

	    // Step 5: Logic to remove the highest priced product
	    List<WebElement> prices = driver.findElements(By.xpath("//span[@class='product-unit-price']"));
	    List<WebElement> checkboxElements = driver.findElements(By.name("removefromcart"));

	    double maxPrice = 0;
	    WebElement maxCheckbox = null;

	    for (int i = 0; i < prices.size(); i++) {
	        String priceText = prices.get(i).getText().replace("$", "").trim();
	        double priceValue = Double.parseDouble(priceText);

	        if (priceValue > maxPrice) {
	            maxPrice = priceValue;
	            maxCheckbox = checkboxElements.get(i);
	        }
	    }

	    // Step 6: Remove highest priced product
	    if (maxCheckbox != null) {
	        maxCheckbox.click();
	        Thread.sleep(1500);
	        driver.findElement(By.name("updatecart")).click();
	        Thread.sleep(2000);
	        System.out.println("Highest priced product $" + maxPrice + " removed successfully!");
	    } else {
	        System.out.println("No products found in the cart to remove.");
	    }

	    // Step 7: Logout and close browser
	    logout();
	    Thread.sleep(2000);
	    posCondition1();
	    System.out.println("Test case 3 - Passed");
	}

}
