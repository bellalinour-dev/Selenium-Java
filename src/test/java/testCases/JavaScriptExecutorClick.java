package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorClick {

	public static void main(String[] args) {
		//open chrome browser
		WebDriver driver = new ChromeDriver(); 

		//open url app
		driver.get("https://qatraining.fr/pages/features/login.html");

		//maximize browser
		driver.manage().window().maximize();
		
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));
		
		//click on login button using JavascriptExecutor
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", btnLogin);
		
		//accept alert 
		driver.switchTo().alert().accept();
		
		driver.quit();


	}

}
