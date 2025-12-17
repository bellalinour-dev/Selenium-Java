


package testCases;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JavaScriptExecutorFillData {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		//open url app
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		//  ATTENTE EXPLICITE pour laisser le formulaire s'afficher
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Attendre que les champs soient visibles
		WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

		WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));

		// Appeler la méthode JavaScriptExecutorFillData
		javaScriptExecutorFillData(driver, username, "Admin");
		javaScriptExecutorFillData(driver, password, "admin123");
	}

	// Methode JavaScript
	public static void javaScriptExecutorFillData(WebDriver driver, WebElement element, String value) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].value = arguments[1];", element, value);
	}

}



