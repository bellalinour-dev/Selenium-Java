package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;


public class LoginPageFirefox {


	public static void main(String[] args) throws InterruptedException {

		//open chrome browser
		WebDriver driver = new FirefoxDriver(); 

		//open url app
		driver.get("https://qatraining.fr/pages/features/login.html");

		//maximize browser
		driver.manage().window().maximize();
		
		Thread.sleep(5000); 

		//Retrieve element
		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));

		//Actions 
		username.clear();
		username.sendKeys("nour@test.com");

		password.clear();
		password.sendKeys("Nour123");

		btnLogin.click();

		//accept Alert
		driver.switchTo().alert().accept();
		driver.quit();





	}




}


