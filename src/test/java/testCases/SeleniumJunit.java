package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test; 

public class SeleniumJunit {

	private WebDriver driver;


	@BeforeEach
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://qatraining.fr/pages/features/login.html");
	}


	@Test
	public void validUserCredentail() {
		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']")); 

		username.clear();
		username.sendKeys("Noor");

		password.clear();
		password.sendKeys("Noor123");

		btnLogin.click();
	}

	@Test
	public void invalidUserCredentail() {
		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']")); 

		username.clear();
		username.sendKeys("Ines");

		password.clear();
		password.sendKeys("Ines123");

		btnLogin.click();

	}

	@AfterEach
	public void tearDown( ) {
		driver.quit();
	}

}
