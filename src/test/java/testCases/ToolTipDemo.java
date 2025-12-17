package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToolTipDemo {

	public static void main(String[] args) {
		//open chrome browser
		WebDriver driver = new ChromeDriver();

		//open url app
		driver.get("https://qatraining.fr/pages/features/tooltip.html");

		//maximize url 
		driver.manage().window().maximize();
		
		WebElement toolTip = driver.findElement(By.xpath("//div[@class='tooltip-classic']"));
		//DomAttribute pour JS (REACT JS)
		String textToolTip = toolTip.getDomAttribute("data-tooltip");
		System.out.println("the Tool Tip is : " + textToolTip );

		driver.quit();
		
		//DomAttribute pour Angular 
		//String textToolTip = toolTip.getDomProperty("data-tooltip");
	}

}
