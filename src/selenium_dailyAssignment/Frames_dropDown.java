package selenium_dailyAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Frames_dropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://files.wiseapp.live/upload_files/6932afb3c05630afe5a997f1/upload_bf5a5ffc-199b-4418-bd12-3831fe417c43.html");
		
		WebElement frame1 = driver.findElement(By.tagName("iframe"));
		driver.switchTo().frame(frame1);
		
		WebElement colorDropdown = driver.findElement(By.id("colorDropdown")); 
		
		Select color = new Select(colorDropdown);
		color.selectByValue("green");
		
		driver.quit();
	
	}

}
