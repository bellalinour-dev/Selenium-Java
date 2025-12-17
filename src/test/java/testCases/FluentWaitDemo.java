package testCases;

import java.time.Duration;
import java.util.function.Function;   // bon import
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import java.util.NoSuchElementException;

public class FluentWaitDemo {

	public static void main(String[] args) throws InterruptedException {  // ✅ ajout de throws InterruptedException

		// Démarrer le navigateur
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// Maximiser la fenêtre
		driver.manage().window().maximize();

		// Pause 3 secondes
		Thread.sleep(3000);

		// Remplir le nom d'utilisateur
		driver.findElement(By.name("username")).sendKeys("Admin");

		// Remplir le mot de passe
		driver.findElement(By.name("password")).sendKeys("admin123");

		// Création du FluentWait
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))        // durée max d’attente
				.pollingEvery(Duration.ofSeconds(5))        // vérifie toutes les 5 secondes
				.ignoring(NoSuchElementException.class);    // ignore cette exception

		// Utilisation du FluentWait pour attendre que le bouton devienne cliquable
		WebElement bouton = wait.until(new Function<WebDriver, WebElement>() {
			public WebElement apply(WebDriver driver) {
				WebElement element = driver.findElement(By.xpath("//button[@type='submit']"));
				if (element.isEnabled()) {
					System.out.println("Bouton trouvé et cliquable !");
					return element;
				} else {
					System.out.println("Bouton pas encore prêt, nouvelle vérification...");
					return null;
				}
			}
		});

		// Cliquer sur le bouton
		bouton.click();

		// Fermer le navigateur
		driver.quit();
	}
}