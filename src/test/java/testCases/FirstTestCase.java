package testCases;

import java.time.Duration;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FirstTestCase {

	public static void main(String[] args) throws InterruptedException {
		
		
		//open chrome browse
		WebDriver driver = new ChromeDriver();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//open url app
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//maximize browser
		driver.manage().window().maximize();
		
		//wait 3 sec
		Thread.sleep(3000);
		
		//clear field Username
		driver.findElement(By.name("username")).clear();
		
		//fill Username
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		//fill password
	    driver.findElement(By.name("password")).sendKeys("admin123");
	    
	    //clear field password
	  	driver.findElement(By.name("password")).clear();
	    
	    //click on login 
	    //driver.findElement(By.xpath("//button[@type="submit"]")).click();
	  
	    
	    //click on login with explicit wait
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    WebElement btnLogin;
	    btnLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']")));
	    btnLogin.click();
	    
	   //wait 3 sec
	   Thread.sleep(5000);
	  		 
	    
	    //validation of home page
	    String homePage = driver.findElement(By.xpath("//h6[normalize-space()= 'Dashboard']")).getText();
	    Assertions.assertEquals(homePage, "Dashboard");
	    
	    
	    //kill session
	    driver.quit();
	    
	    
	    
	    
	    
	    
	    
	    
	   
	}

}
