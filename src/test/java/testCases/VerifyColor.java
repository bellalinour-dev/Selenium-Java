package testCases;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;

public class VerifyColor {


	public static void main(String[] args) {

		//open chrome browser
		WebDriver driver = new ChromeDriver();

		//open url app
		driver.get("https://qatraining.fr/pages/features/colored-button.html");

		//maximize url 
		driver.manage().window().maximize();

		String color = driver.findElement(By.id("blue-button")).getCssValue("background-color");
		Color color1 = Color.fromString(color);
		
		String actualColor = color1.asHex();
		System.out.println(actualColor);
		Assertions.assertEquals("#007bff", actualColor);
		//driver.quit();
	}

}
