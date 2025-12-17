package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PlaceHolderDemo {

	public static void main(String[] args) {

		//open chrome browser
		WebDriver driver = new ChromeDriver();

		//open url app
		driver.get("https://qatraining.fr/pages/features/placeholder.html");

		//maximize url 
		driver.manage().window().maximize();

		WebElement placeHolder = driver.findElement(By.id("modern-input"));
		String textPlaceHolder = placeHolder.getDomAttribute("placeholder");
		System.out.println("the Place Holder is : "+ textPlaceHolder );

		driver.quit(); 


	}

}
