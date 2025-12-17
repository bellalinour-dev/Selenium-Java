package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverDemo {

	public static void main(String[] args) {

		//open chrome browser
		WebDriver driver = new ChromeDriver(); 

		//open url app
		driver.get("https://qatraining.fr/pages/features/mouse-hover.html");

		//maximize browser
		driver.manage().window().maximize();

		WebElement mouseHover= driver.findElement(By.xpath("//button[@class='hover-button']"));

		//instantiate actions class
		Actions actions = new Actions(driver); 
		actions.moveToElement(mouseHover).perform();
	}

}
