package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownMultiSelectDemo {

	public static void main(String[] args) throws InterruptedException {
		
		//open Chrome browser
		WebDriver driver =new ChromeDriver();
		
		//open URL app
		driver.get("https://qatraining.fr/pages/features/dropdown.html");
		
		//maximize browser
		driver.manage().window().maximize();
		
		WebElement multiList = driver.findElement(By.id ("multiselect-dropdown"));
		multiList.click();
		
		// Cliquer sur Option 1
		driver.findElement(By.xpath("//label[normalize-space()='Option 1']")).click();
		
		// Cliquer sur Option 3
		driver.findElement(By.xpath("//label[normalize-space()='Option 3']")).click();
		
		Thread.sleep(5000); 
		
          // Dé-sélectionner une option
		driver.findElement(By.xpath("//label[normalize-space()='Option 3']")).click();
            
	
       // driver.quit();
    
	

	}

}
