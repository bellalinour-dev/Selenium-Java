package testCases;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TrainingDemo {

	public static void main(String[] args) {
		// DoubleClick 

		//open Browser Chrome
		WebDriver driver = new ChromeDriver();

		//open Url app
		driver.get("https://qatraining.fr/pages/features/double-click.html");

		//maximize browser 
		driver.manage().window().maximize();
		
		WebElement btnDoubleClick = driver.findElement(By.id("double-click-btn"));
		
		//instantiate actions class
		 Actions actions = new Actions(driver);
		 actions.doubleClick(btnDoubleClick).perform();
		 
		 //perform ==> do something//
		 //.build ==> plusieurs ou une  actions en même temps //
		 
	
		 //validation home page
		 String success_message = driver.findElement(By.id("success-message")).getText();
		 Assertions.assertEquals(success_message, "Double clic détecté avec succès !");
		 driver.quit(); 
		 
		
		 
		
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		
		
		
		







	}

}
