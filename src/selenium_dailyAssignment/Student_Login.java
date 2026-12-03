package selenium_dailyAssignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Student_Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_d3ff7925-9ebc-4df2-aeb7-4df8fd205090.html");
		
		
		WebElement username = driver.findElement(By.id("username"));
		username.sendKeys("gsit");
		
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys("gsit@123");
		
		List<WebElement> colors = driver.findElements(By.cssSelector("input[name='color']"));
		
		for (WebElement color : colors) {
			
			if (!color.isSelected() && color.isEnabled()) {
		        color.click();
		}
	}
		driver.quit();	}
}
