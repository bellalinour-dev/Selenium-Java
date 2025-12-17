package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownMultiSelectDemo1 {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();


		driver.get("https://demoqa.com/select-menu");


		driver.manage().window().maximize();


		WebElement multiselectMenu = driver.findElement(By.id("cars"));


		// create a select object 
		Select multiSelect = new Select(multiselectMenu);


		//check if the select element supports multiple selections 
		if(multiSelect.isMultiple()) { 
			int[] indices = { 1,2,3};
			for(int index :indices) {
				multiSelect.selectByIndex(index);

			}

			//deselect the 3rd option 
			multiSelect.deselectByIndex(2);

		}


	}

}
