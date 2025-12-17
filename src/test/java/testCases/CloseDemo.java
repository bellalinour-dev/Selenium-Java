package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseDemo {

	public static void main(String[] args) {
		//open chrome browser
		WebDriver driver = new ChromeDriver(); 

		//open url app
		driver.get("https://qatraining.fr/index.html");

		//maximize browser
		driver.manage().window().maximize();

		WebElement iconeRessource= driver.findElement(By.xpath("//a[@aria-label='Redirection vers GitHub']//div[@class='icon-container']"));
		iconeRessource.click();
		driver.close();
		

	}
	
}


