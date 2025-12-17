package testCases;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickDemo {

	public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver(); 
		
		//open url app
		driver.get("https://qatraining.fr/pages/features/double-click.html");
		
		//maximize browser
	    driver.manage().window().maximize();
	    
	    WebElement btnDoubleClick= driver.findElement(By.id("double-click-btn"));
	     
	     //instantiate actions class
	     Actions actions = new Actions(driver);
	     actions.doubleClick(btnDoubleClick).build().perform();
	     
	     String success_message = driver.findElement(By.id("success-message")).getText();
	     Assertions.assertEquals(success_message, "Double clic détecté avec succés !");
	     driver.quit();
	    		 
	     
	     
	     
	   

	}

}
