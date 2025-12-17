package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestMulti {

	public static void main(String[] args) {
			
				WebDriver driver = new ChromeDriver();
				driver.get("https://qatraining.fr/pages/features/dropdown.html");
				driver.manage().window().maximize();

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

				// Ouvrir le dropdown
				WebElement multiList = wait.until(ExpectedConditions.elementToBeClickable(By.id("multiselect-dropdown")));
				multiList.click();

				// Cliquer sur Option 1
				WebElement option1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[normalize-space()='Option 1']")));
				option1.click();

				// Cliquer sur Option 3
				WebElement option3 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[normalize-space()='Option 3']")));
				option3.click();

				// Dé-sélectionner Option 3
				option3.click();

				// driver.quit();
			}
		

	}


