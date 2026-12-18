package selenium_WeeklyAssignment;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class AirBnB_Validation {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://www.airbnb.co.in/");

		Thread.sleep(3000);
		closeAdPopupIfPresent(driver);

		WebElement searchDestination = driver.findElement(By.xpath("//input[@id='bigsearch-query-location-input']"));
		searchDestination.sendKeys("lonavala");
		Thread.sleep(2000);

		WebElement lonavalaOption = driver.findElement(
				By.xpath("//div[@id='bigsearch-query-location-suggestion-0']//*[contains(translate(.,'LONAVALA','lonavala'),'lonavala')][1]")
				);
		lonavalaOption.click();
		Thread.sleep(2000);

		WebElement CheckIn = driver.findElement(By.xpath("//button[@data-state--date-string='2026-12-29']"));
		CheckIn.click();
		Thread.sleep(1000);

		WebElement CheckOut = driver.findElement(By.xpath("//button[@data-state--date-string='2026-12-30']"));
		CheckOut.click();
		Thread.sleep(1000);


		Thread.sleep(1500);
		WebElement guestsBtn = driver.findElement(
				By.xpath("//div[@role='button' and .//div[normalize-space()='Who']]")
				);
		guestsBtn.click();
		Thread.sleep(1000);

		WebElement addAdults = driver.findElement(By.xpath("//button[@data-testid='stepper-adults-increase-button']"));
		addAdults.click();
		Thread.sleep(500);
		addAdults.click();
		Thread.sleep(1000);


		WebElement addPets = driver.findElement(
				By.xpath("//button[@data-testid='stepper-pets-increase-button'] | //button[contains(@aria-label,'pets') and (contains(@aria-label,'increase') or contains(@aria-label,'add'))]")
				);
		addPets.click();
		Thread.sleep(1000);


		driver.findElement(By.xpath("//button[@data-testid='structured-search-input-search-button']")).click();
		Thread.sleep(4000);
		closeAdPopupIfPresent(driver);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Scroll down in steps to trigger first 10 cards
		for (int i = 0; i <= 3; i++) {
			js.executeScript("window.scrollBy(0, 700);");
			Thread.sleep(1200);
		}

		List<WebElement> priceList = driver.findElements(By.xpath("//span[contains(text(),'₹') and not(.//span[contains(text(),'₹')])]"));

		int sum = 0;
		for (int i = 0; i < 10; i++) {
			String priceText = priceList.get(i).getText().trim();
			String firstPrice = priceText.split("₹")[1].split("\\s+")[0];
			int price = Integer.parseInt(firstPrice.replaceAll("[^0-9]", ""));
		    sum += price;
		}

		if (sum / 10 < 10000) {
		    System.out.println("PASS: Top 10 results average price is < 10000");
		} else {
		    System.out.println("FAIL: Top 10 results average price is >= 10000");
		}
		driver.quit();
	}

	// Call this right after page load, right after Search, and right before Filters
	public static void closeAdPopupIfPresent(WebDriver driver) throws InterruptedException {
		List<WebElement> adCloseBtns = driver.findElements(
				By.xpath("//*[@data-testid='modal-container']//button[contains(@aria-label,'Close') or contains(@aria-label,'close') or contains(@aria-label,'Dismiss')]")
				);
		if (adCloseBtns.size() > 0) {
			adCloseBtns.get(0).click();
			Thread.sleep(1000);
		} }
}
