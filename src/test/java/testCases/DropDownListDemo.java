package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownListDemo {

	public static void main(String[] args) throws InterruptedException {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver(); 
		
		//open url app
		driver.get("https://qatraining.fr/pages/features/dropdown.html");
		
		//maximize browser
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		WebElement list = driver.findElement(By.id("dropdown-menu"));
		
		Select dropDownList = new Select(list);

		
		//Select By Value
		//dropDownList.selectByValue("2");
		
		//Select By Index
	    //dropDownList.selectByIndex(3);
		
		//Select By Visible Text
		dropDownList.selectByVisibleText("option1");
		
		//driver.close();
		
		
	}

}
