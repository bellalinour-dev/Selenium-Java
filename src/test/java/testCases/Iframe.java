package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {

	public static void main(String[] args) throws InterruptedException {

		//open chrome browser
		WebDriver driver = new ChromeDriver();

		//open url app
		driver.get("https://qatraining.fr/pages/features/frame-button.html");

		//maximize browser
		driver.manage().window().maximize();
		

		//Switching to the frame
		driver.switchTo().frame("button-frame");

		WebElement frame = driver.findElement(By.id("frame-button"));
		frame.click();

		//We need to Accept the alert first
		driver.switchTo().alert().accept();

		//Switch to the default frame
		driver.switchTo().defaultContent();


		driver.quit(); 
		
		
		
	}

}
