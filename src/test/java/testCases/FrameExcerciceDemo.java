package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameExcerciceDemo {

	public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver(); 
		
		//open url app 
		driver.get("https://www.rediff.com/");
		
		// maximize browser
		driver.manage().window().maximize(); 
		
		//switching to the frame 
		driver.switchTo().frame("moneyiframe"); 
		
		WebElement nse = driver.findElement(By.id("nseindex")); 
		
		String valueNse = nse.getText();
		System.out.println("the NSE Value  is : "  + valueNse);
		
		driver.quit(); 
		
	}

}
