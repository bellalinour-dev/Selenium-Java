package testCases;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;

public class WebElementCommands {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/login.html";
		driver.get(url);
		driver.manage().window().maximize();

		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));

		//fill username
		username.clear();
		username.sendKeys("Noor");

		//Fill password
		password.clear();
		password.sendKeys("Test123");

		//Click on login button
		btnLogin.click(); 


		//Accept Alert
		driver.switchTo().alert().accept(); 

		//Size of element 
		Dimension dimension = btnLogin.getSize(); 
		System.out.println("Height: "+ dimension.height );
		System.out.println("Width: "+ dimension.width );

		//Localization of element 
		Point point = username.getLocation();
		System.out.println("X coordinate: " + point.x);
		System.out.println("Y coordinate: " + point.y);

		//Vérifier si un élement est affiché
		boolean result1 = username.isDisplayed();
		System.out.println(result1);

		//Vérifier si un élement est affiché 
		boolean result2 = password.isEnabled();
		System.out.println(result2);

		//Vérifier si un élement existe
		List<WebElement> loginBtn = driver.findElements(By.xpath("//button[normalize-space()='Se connecter']"));

		if (loginBtn.size() !=0) {
			System.out.println("The login button exist");
		}
		else {
			System.out.println("The login button dosn't exist");

		}
	}
}




