package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyAndPaste {

	public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();
		
		//open url app
		driver.get("https://qatraining.fr/pages/features/copy-paste.html");
		
		//maximize url 
		driver.manage().window().maximize();
		
		WebElement copyField = driver.findElement(By.id("copy-field"));
		
		WebElement pasteField = driver.findElement(By.id("paste-area"));
		
		
				copyField.sendKeys("adopter de bonnes pratique de test");
				copyField.sendKeys(Keys.chord(Keys.CONTROL,"a"));
				copyField.sendKeys(Keys.chord(Keys.CONTROL,"c"));
				pasteField.sendKeys(Keys.chord(Keys.CONTROL,"v"));
				
				
				driver.quit(); 
				
				

	}

}
