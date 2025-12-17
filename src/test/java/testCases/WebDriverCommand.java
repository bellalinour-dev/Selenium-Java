package testCases;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverCommand {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();

		String url = "https://qatraining.fr/pages/features/login.html";
		driver.get(url);

		driver.manage().window().maximize();
		String titlePage = driver.getTitle();
		int lengthTitlePage = titlePage.length();
		System.out.println("The title of the page is :"+ titlePage);
		System.out.println("The length of the title of the page is :"+ lengthTitlePage);


		String actualUrl = driver.getCurrentUrl();
		if(actualUrl.equals(url)) {
			System.out.println("Verification is successfull- the correct url is oppened");

		}else {

			System.out.println("Verification is failed- An incorrect url is oppened");

		}

		String sourcePage = driver.getPageSource();
		int lengthSourcePage = sourcePage.length();
		System.out.println("The length of the source page is :" + lengthSourcePage);
		
		String textToCheck = "hello Selenium";
		Assertions.assertFalse(sourcePage.contains(textToCheck));
		driver.quit();






	}

}
