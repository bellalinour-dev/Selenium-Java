package testCases;

import java.time.Duration;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Training {
	
	public static void main(String[] args) throws InterruptedException {

       //open Chrome Browser
		WebDriver Driver = new ChromeDriver() ; 
		
	   //implicit wait 
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		//open url app
		Driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//maximize browser
		Driver.manage().window().maximize();

		//wait 3 sec
		Thread.sleep(3000);
		
		//clear Field username 
		Driver.findElement(By.name("username")).clear();

		//fill username
		Driver.findElement(By.name("username")).sendKeys("Admin");
		
		//clear Field username 
		Driver.findElement(By.name("password")).clear();

		//fill password
		Driver.findElement(By.name("password")).sendKeys("admin123");

		//click on login 
		//Driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//click on login with explicit wait
		WebDriverWait wait = new WebDriverWait(Driver, Duration.ofSeconds(20));
        WebElement btnLogin;
        btnLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']")));
        btnLogin.click();
        
        //wait 3 sec
        Thread.sleep(5000);
        
        //validation home page
        String homePage = Driver.findElement(By.xpath("//h6[normalize-space()='Dashboard']")).getText();
        Assertions.assertEquals(homePage, "Dashboard");
        
       //kill session
		Driver.quit();




	}
}
