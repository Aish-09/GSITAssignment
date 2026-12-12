package selenium_WeeklyAssignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataPrint_Xpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.engineerdiaries.com/selenium");

		driver.manage().window().maximize();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		List<WebElement>headers = driver.findElements(
				By.xpath("//table[@data-testid='user-table']/thead/tr/th")
				);

		System.out.println(" 1) :" );
		for (WebElement header : headers) {
			System.out.print(header.getText() + "\t");
		}
		System.out.println();


		List<WebElement> reportIds = driver.findElements(
				By.xpath("//table[@data-testid='user-table']/tbody/tr/td[4]/a")
				);
		System.out.print("2) ");
		for (WebElement id : reportIds) {
			System.out.print(id.getText() + " ");
		}
		System.out.println();

		List<WebElement> arjunCells = driver.findElements(
				By.xpath("//td[text()='Arjun Desai']/parent::tr/td")
				);
		System.out.print("3) ");
		for (WebElement cell : arjunCells) {
			System.out.print(cell.getText() + "\t");
		}
		System.out.println();

		List<WebElement> empIds = driver.findElements(
				By.xpath("//table[@data-testid='user-table']/tbody/tr/td[1]")
				);
		System.out.print("4) ");
		for (WebElement empId : empIds) {
			System.out.print(empId.getText() + " ");
		}
		System.out.println();

		List<WebElement> firstFiveDepts = driver.findElements(
				By.xpath("//table[@data-testid='user-table']/tbody/tr[position() <= 5]/td[3]")
				);
		System.out.print("5) ");
		for (WebElement dept : firstFiveDepts) {
			System.out.print(dept.getText() + " ");
		}
		System.out.println();

		driver.quit();


	}

}
