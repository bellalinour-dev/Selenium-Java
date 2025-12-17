package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropiDemo {

	public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver(); 

		//open url app
		driver.get("https://qatraining.fr/pages/features/drag-drop.html");

		//maximize browser
		driver.manage().window().maximize();

		WebElement source= driver.findElement(By.id("drag-item"));
		WebElement target = driver.findElement(By.id("drop-zone"));

		//instantiate actions class
		Actions actions = new Actions(driver);
		actions.dragAndDrop(source, target).perform();
		
		String success_message = driver.findElement(By.id("success-popup")).getText();
		if (success_message.equals("Déposé avec succés !")) {
         System.out.println("Passe: source is dropped to target as expected");
		} else { 
			System.out.println("Fail: source could not be dropped to target as expected ");
		}
		driver.quit();
		
	}

}
