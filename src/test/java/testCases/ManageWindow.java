package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ManageWindow {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/login.html";
		driver.get(url);
		driver.manage().window().maximize();

		//Go back 
		driver.navigate().back();
		Thread.sleep(3000);

		//Go forward
		driver.navigate().forward();
		Thread.sleep(3000);

		//Refresh
		driver.navigate().refresh();

		driver.quit();



	}

}
